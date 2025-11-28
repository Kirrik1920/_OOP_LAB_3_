package org.example.bank.parser;

import org.example.bank.model.Deposit;
import org.example.bank.model.DepositType;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * DOM-based implementation of {@link DepositParser}.
 */
public final class DomDepositParser implements DepositParser {

    @Override
    public List<Deposit> parse(InputStream inputStream) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        factory.setNamespaceAware(true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(inputStream);
        document.getDocumentElement().normalize();

        NodeList depositNodes = document.getElementsByTagName("Deposit");
        List<Deposit> deposits = new ArrayList<>();
        for (int i = 0; i < depositNodes.getLength(); i++) {
            Node node = depositNodes.item(i);
            if (node.getNodeType() != Node.ELEMENT_NODE) {
                continue;
            }
            deposits.add(buildDeposit((Element) node));
        }
        return deposits;
    }

    private Deposit buildDeposit(Element element) {
        Deposit.Builder builder = Deposit.builder()
                .id(element.getAttribute("id"))
                .type(DepositType.fromValue(element.getAttribute("type")))
                .bankName(textContent(element, "Name"))
                .country(textContent(element, "Country"))
                .depositor(textContent(element, "Depositor"))
                .accountId(textContent(element, "AccountId"))
                .amount(new BigDecimal(textContent(element, "AmountOnDeposit")))
                .currency(attributeValue(element, "AmountOnDeposit", "currency"))
                .profitability(new BigDecimal(textContent(element, "Profitability")))
                .timeConstraints(Integer.parseInt(textContent(element, "TimeConstraints")))
                .timeUnit(attributeValue(element, "TimeConstraints", "unit"));
        return builder.build();
    }

    private String textContent(Element parent, String tagName) {
        return parent.getElementsByTagName(tagName).item(0).getTextContent().trim();
    }

    private String attributeValue(Element parent, String tagName, String attribute) {
        Element child = (Element) parent.getElementsByTagName(tagName).item(0);
        return child.getAttribute(attribute);
    }
}

