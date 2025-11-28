package org.example.bank.transform;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Applies XSL transformations to the bank XML.
 */
public final class BankXmlTransformer {

    public void transform(Path xml, Path xsl, Path target) throws IOException, TransformerException {
        try (InputStream xmlStream = Files.newInputStream(xml);
             InputStream xslStream = Files.newInputStream(xsl);
             OutputStream outputStream = Files.newOutputStream(target)) {
            transform(new StreamSource(xmlStream), new StreamSource(xslStream), new StreamResult(outputStream));
        }
    }

    public void transform(Source xmlSource, Source xslSource, Result target) throws TransformerException {
        TransformerFactory factory = TransformerFactory.newInstance();
        factory.setFeature(javax.xml.XMLConstants.FEATURE_SECURE_PROCESSING, true);
        Transformer transformer = factory.newTransformer(xslSource);
        transformer.transform(xmlSource, target);
    }
}

