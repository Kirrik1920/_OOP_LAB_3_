package org.example;

import org.example.bank.comparator.DepositComparators;
import org.example.bank.model.Deposit;
import org.example.bank.parser.DepositParser;
import org.example.bank.parser.DomDepositParser;
import org.example.bank.parser.SaxDepositParser;
import org.example.bank.parser.StaxDepositParser;
import org.example.bank.service.BankService;
import org.example.bank.transform.BankXmlTransformer;
import org.example.bank.validation.BankXmlValidator.ValidationResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public final class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) throws Exception {
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        byte[] xmlContent = readResource(classLoader, "bank.xml");
        byte[] xsdContent = readResource(classLoader, "bank.xsd");

        BankService bankService = new BankService(xmlContent, xsdContent);
        ValidationResult validationResult = bankService.validate();
        if (!validationResult.valid()) {
            LOGGER.error("XML validation failed: {}", validationResult.message());
            return;
        }
        LOGGER.info("XML validation successful");

        Map<String, List<Deposit>> parsed = Map.of(
                "DOM", bankService.parse(new DomDepositParser()),
                "SAX", bankService.parse(new SaxDepositParser()),
                "StAX", bankService.parse(new StaxDepositParser())
        );

        parsed.forEach((parserName, deposits) ->
                LOGGER.info("{} parser loaded {} deposits", parserName, deposits.size()));

        List<Deposit> sortedByProfit = bankService.sort(parsed.get("DOM"), DepositComparators.byProfitabilityDescending());
        LOGGER.info("Top profitable deposits:");
        sortedByProfit.forEach(deposit ->
                LOGGER.info("{} ({}) -> {}% annually", deposit.getBankName(), deposit.getDepositor(), deposit.getProfitability()));

        generateGroupedXml(xmlContent, classLoader);
    }

    private static byte[] readResource(ClassLoader classLoader, String resource) throws IOException {
        try (InputStream stream = classLoader.getResourceAsStream(resource)) {
            if (stream == null) {
                throw new IOException("Resource not found: " + resource);
            }
            return stream.readAllBytes();
        }
    }

    private static void generateGroupedXml(byte[] xmlContent, ClassLoader classLoader) throws Exception {
        Path output = Path.of("target", "grouped-bank.xml");
        Files.createDirectories(output.getParent());
        BankXmlTransformer transformer = new BankXmlTransformer();
        try (InputStream xmlStream = new ByteArrayInputStream(xmlContent);
             InputStream xslStream = classLoader.getResourceAsStream("group-by-type.xsl");
             var outputStream = Files.newOutputStream(output)) {
            if (xslStream == null) {
                throw new IOException("group-by-type.xsl resource is missing");
            }
            transformer.transform(new StreamSource(xmlStream), new StreamSource(xslStream), new StreamResult(outputStream));
            LOGGER.info("Grouped XML generated at {}", output.toAbsolutePath());
        }
    }
}