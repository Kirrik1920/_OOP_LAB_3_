package org.example.bank.validation;

import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/**
 * Validates XML documents using the provided XSD schema.
 */
public final class BankXmlValidator {

    public ValidationResult validate(byte[] xmlContent, byte[] xsdContent) {
        try (InputStream xmlStream = new ByteArrayInputStream(xmlContent);
             InputStream xsdStream = new ByteArrayInputStream(xsdContent)) {
            return validate(xmlStream, xsdStream);
        } catch (IOException | SAXException ex) {
            return ValidationResult.invalid(ex.getMessage());
        }
    }

    public ValidationResult validate(URL xmlUrl, URL xsdUrl) {
        try (InputStream xmlStream = xmlUrl.openStream();
             InputStream xsdStream = xsdUrl.openStream()) {
            return validate(xmlStream, xsdStream);
        } catch (IOException | SAXException ex) {
            return ValidationResult.invalid(ex.getMessage());
        }
    }

    private ValidationResult validate(InputStream xmlStream, InputStream xsdStream) throws IOException, SAXException {
        SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        Source schemaSource = new StreamSource(xsdStream);
        Schema schema = schemaFactory.newSchema(schemaSource);
        Validator validator = schema.newValidator();
        validator.validate(new StreamSource(xmlStream));
        return ValidationResult.success();
    }

    /**
     * Simple immutable validation result.
     */
    public record ValidationResult(boolean valid, String message) {

        public static ValidationResult success() {
            return new ValidationResult(true, "Document is valid");
        }

        public static ValidationResult invalid(String message) {
            return new ValidationResult(false, message);
        }
    }
}

