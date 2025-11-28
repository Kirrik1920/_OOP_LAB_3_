package org.example.bank.model;

import java.util.Locale;

/**
 * Enumerates supported bank deposit types defined by the XML schema.
 */
public enum DepositType {
    DEMAND("demand"),
    TERM("term"),
    SETTLEMENT("settlement"),
    ACCUMULATIVE("accumulative"),
    SAVINGS("savings"),
    METAL("metal");

    private final String xmlValue;

    DepositType(String xmlValue) {
        this.xmlValue = xmlValue;
    }

    public String getXmlValue() {
        return xmlValue;
    }

    public static DepositType fromValue(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Deposit type value is required");
        }
        final String normalized = value.trim().toLowerCase(Locale.ROOT);
        for (DepositType type : values()) {
            if (type.xmlValue.equals(normalized)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown deposit type: " + value);
    }
}

