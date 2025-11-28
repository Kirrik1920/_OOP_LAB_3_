package org.example.bank.parser;

import org.example.bank.model.Deposit;
import org.example.bank.model.DepositType;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamReader;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * StAX pull parser implementation.
 */
public final class StaxDepositParser implements DepositParser {

    @Override
    public List<Deposit> parse(InputStream inputStream) throws Exception {
        XMLInputFactory factory = XMLInputFactory.newFactory();
        factory.setProperty(XMLInputFactory.SUPPORT_DTD, false);
        factory.setProperty("javax.xml.stream.isSupportingExternalEntities", false);

        XMLStreamReader reader = factory.createXMLStreamReader(inputStream);
        List<Deposit> deposits = new ArrayList<>();
        Deposit.Builder builder = null;
        String currentElement = null;
        String currentAmountCurrency = null;
        String currentTimeUnit = null;

        while (reader.hasNext()) {
            int event = reader.next();
            switch (event) {
                case XMLStreamConstants.START_ELEMENT -> {
                    currentElement = reader.getLocalName();
                    if ("Deposit".equals(currentElement)) {
                        builder = Deposit.builder()
                                .id(reader.getAttributeValue(null, "id"))
                                .type(DepositType.fromValue(reader.getAttributeValue(null, "type")));
                    } else if ("AmountOnDeposit".equals(currentElement)) {
                        currentAmountCurrency = reader.getAttributeValue(null, "currency");
                    } else if ("TimeConstraints".equals(currentElement)) {
                        currentTimeUnit = reader.getAttributeValue(null, "unit");
                    }
                }
                case XMLStreamConstants.CHARACTERS -> {
                    if (builder == null || currentElement == null || reader.isWhiteSpace()) {
                        continue;
                    }
                    String value = reader.getText().trim();
                    if (value.isEmpty()) {
                        continue;
                    }
                    switch (currentElement) {
                        case "Name" -> builder.bankName(value);
                        case "Country" -> builder.country(value);
                        case "Depositor" -> builder.depositor(value);
                        case "AccountId" -> builder.accountId(value);
                        case "AmountOnDeposit" -> builder.amount(new BigDecimal(value));
                        case "Profitability" -> builder.profitability(new BigDecimal(value));
                        case "TimeConstraints" -> builder.timeConstraints(Integer.parseInt(value));
                        default -> {
                        }
                    }
                }
                case XMLStreamConstants.END_ELEMENT -> {
                    String endName = reader.getLocalName();
                    if ("AmountOnDeposit".equals(endName) && builder != null) {
                        builder.currency(currentAmountCurrency);
                        currentAmountCurrency = null;
                    } else if ("TimeConstraints".equals(endName) && builder != null) {
                        builder.timeUnit(currentTimeUnit);
                        currentTimeUnit = null;
                    } else if ("Deposit".equals(endName) && builder != null) {
                        deposits.add(builder.build());
                        builder = null;
                    }
                    currentElement = null;
                }
                default -> {
                }
            }
        }
        reader.close();
        return deposits;
    }
}

