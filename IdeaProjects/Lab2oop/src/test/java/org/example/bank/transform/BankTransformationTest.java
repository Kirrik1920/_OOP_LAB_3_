package org.example.bank.transform;

import org.example.bank.util.TestResources;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

import static org.assertj.core.api.Assertions.assertThat;

class BankTransformationTest {

    @Test
    void groupsDepositsByType() throws Exception {
        byte[] result = transform();
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
        Document document = factory.newDocumentBuilder().parse(new ByteArrayInputStream(result));
        NodeList groups = document.getDocumentElement().getChildNodes();
        assertThat(document.getDocumentElement().getNodeName()).isEqualTo("GroupedBank");
        assertThat(groups.getLength()).isGreaterThanOrEqualTo(3);
        assertThat(document.getElementsByTagName("DEMAND").getLength()).isEqualTo(1);
        assertThat(document.getElementsByTagName("TERM").getLength()).isEqualTo(1);
    }

    private byte[] transform() throws Exception {
        BankXmlTransformer transformer = new BankXmlTransformer();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        try (InputStream xml = TestResources.open("bank.xml");
             InputStream xsl = TestResources.open("group-by-type.xsl")) {
            transformer.transform(new StreamSource(xml), new StreamSource(xsl), new StreamResult(outputStream));
        }
        return outputStream.toByteArray();
    }
}

