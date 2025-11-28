package org.example.bank.validation;

import org.example.bank.validation.BankXmlValidator.ValidationResult;
import org.example.bank.util.TestResources;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BankValidationTest {

    private final BankXmlValidator validator = new BankXmlValidator();
    private final byte[] schema = TestResources.readBytes("bank.xsd");

    @Test
    void validDocumentPassesValidation() {
        byte[] xml = TestResources.readBytes("bank.xml");
        ValidationResult result = validator.validate(xml, schema);
        assertThat(result.valid()).isTrue();
    }

    @Test
    void invalidDocumentFailsValidation() {
        byte[] xml = TestResources.readBytes("bank-invalid.xml");
        ValidationResult result = validator.validate(xml, schema);
        assertThat(result.valid()).isFalse();
        assertThat(result.message()).containsIgnoringCase("cvc");
    }
}

