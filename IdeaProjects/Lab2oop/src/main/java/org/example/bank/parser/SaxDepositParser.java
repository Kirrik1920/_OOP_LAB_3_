package org.example.bank.parser;

import org.example.bank.model.Deposit;
import org.example.bank.model.DepositType;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.XMLConstants;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * SAX-based streaming parser.
 */
public final class SaxDepositParser implements DepositParser {

    @Override
    public List<Deposit> parse(InputStream inputStream) throws Exception {
        SAXParserFactory factory = SAXParserFactory.newInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        factory.setNamespaceAware(true);
        SAXParser parser = factory.newSAXParser();
        DepositHandler handler = new DepositHandler();
        parser.parse(new InputSource(inputStream), handler);
        return handler.getDeposits();
    }

    private static final class DepositHandler extends DefaultHandler {
        private final List<Deposit> deposits = new ArrayList<>();
        private Deposit.Builder currentBuilder;
        private StringBuilder currentValue;
        private String currentAmountCurrency;
        private String currentTimeUnit;

        List<Deposit> getDeposits() {
            return deposits;
        }

        @Override
        public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
            if ("Deposit".equals(qName)) {
                currentBuilder = Deposit.builder()
                        .id(require(attributes, "id"))
                        .type(DepositType.fromValue(require(attributes, "type")));
            } else if ("AmountOnDeposit".equals(qName)) {
                currentAmountCurrency = require(attributes, "currency");
            } else if ("TimeConstraints".equals(qName)) {
                currentTimeUnit = require(attributes, "unit");
            }
            currentValue = new StringBuilder();
        }

        @Override
        public void characters(char[] ch, int start, int length) {
            if (currentValue != null) {
                currentValue.append(ch, start, length);
            }
        }

        @Override
        public void endElement(String uri, String localName, String qName) {
            String value = currentValue == null ? "" : currentValue.toString().trim();
            if (currentBuilder == null) {
                return;
            }
            switch (qName) {
                case "Name" -> currentBuilder.bankName(value);
                case "Country" -> currentBuilder.country(value);
                case "Depositor" -> currentBuilder.depositor(value);
                case "AccountId" -> currentBuilder.accountId(value);
                case "AmountOnDeposit" -> {
                    currentBuilder.amount(new BigDecimal(value));
                    currentBuilder.currency(currentAmountCurrency);
                    currentAmountCurrency = null;
                }
                case "Profitability" -> currentBuilder.profitability(new BigDecimal(value));
                case "TimeConstraints" -> {
                    currentBuilder.timeConstraints(Integer.parseInt(value));
                    currentBuilder.timeUnit(currentTimeUnit);
                    currentTimeUnit = null;
                }
                case "Deposit" -> {
                    deposits.add(currentBuilder.build());
                    currentBuilder = null;
                }
                default -> {
                }
            }
            currentValue = null;
        }

        private String require(Attributes attributes, String name) throws SAXException {
            String value = attributes.getValue(name);
            if (value == null || value.isBlank()) {
                throw new SAXException("Missing attribute: " + name);
            }
            return value;
        }
    }
}

