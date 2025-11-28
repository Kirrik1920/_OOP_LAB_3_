package org.example.bank.comparator;

import org.example.bank.model.Deposit;

import java.math.BigDecimal;
import java.util.Comparator;

/**
 * Predefined comparators for sorting deposits.
 */
public final class DepositComparators {

    private DepositComparators() {
    }

    public static Comparator<Deposit> byAmountDescending() {
        return Comparator.comparing(Deposit::getAmount, Comparator.nullsLast(BigDecimal::compareTo)).reversed();
    }

    public static Comparator<Deposit> byProfitabilityDescending() {
        return Comparator.comparing(Deposit::getProfitability, Comparator.nullsLast(BigDecimal::compareTo)).reversed();
    }

    public static Comparator<Deposit> byCountryThenName() {
        return Comparator.<Deposit, String>comparing(Deposit::getCountry, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(Deposit::getBankName, String.CASE_INSENSITIVE_ORDER);
    }
}

