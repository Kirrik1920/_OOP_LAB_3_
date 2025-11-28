package org.example.bank.service;

import org.example.bank.model.Deposit;
import org.example.bank.parser.DepositParser;
import org.example.bank.validation.BankXmlValidator;
import org.example.bank.validation.BankXmlValidator.ValidationResult;

import java.io.ByteArrayInputStream;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/**
 * High-level facade that validates and parses deposit information.
 */
public final class BankService {

    private final byte[] xmlContent;
    private final byte[] xsdContent;
    private final BankXmlValidator validator;

    public BankService(byte[] xmlContent, byte[] xsdContent) {
        this(xmlContent, xsdContent, new BankXmlValidator());
    }

    public BankService(byte[] xmlContent, byte[] xsdContent, BankXmlValidator validator) {
        this.xmlContent = Objects.requireNonNull(xmlContent, "xmlContent is required");
        this.xsdContent = Objects.requireNonNull(xsdContent, "xsdContent is required");
        this.validator = Objects.requireNonNull(validator, "validator is required");
    }

    public ValidationResult validate() {
        return validator.validate(xmlContent, xsdContent);
    }

    public List<Deposit> parse(DepositParser parser) throws Exception {
        Objects.requireNonNull(parser, "parser is required");
        try (ByteArrayInputStream inputStream = new ByteArrayInputStream(xmlContent)) {
            return parser.parse(inputStream);
        }
    }

    public List<Deposit> sort(List<Deposit> deposits, Comparator<Deposit> comparator) {
        return deposits.stream()
                .sorted(comparator)
                .toList();
    }

    public byte[] getXmlContent() {
        return xmlContent.clone();
    }
}

