package org.example.bank.util;

import org.example.bank.model.Deposit;
import org.example.bank.model.DepositType;

import java.math.BigDecimal;
import java.util.List;

public final class SampleDeposits {

    private SampleDeposits() {
    }

    public static List<Deposit> expectedDeposits() {
        return List.of(
                Deposit.builder()
                        .id("dep1")
                        .type(DepositType.DEMAND)
                        .bankName("Future Bank")
                        .country("Ukraine")
                        .depositor("Olena Sydorenko")
                        .accountId("UA123456789012")
                        .amount(new BigDecimal("150000.00"))
                        .currency("UAH")
                        .profitability(new BigDecimal("7.50"))
                        .timeConstraints(12)
                        .timeUnit("months")
                        .build(),
                Deposit.builder()
                        .id("dep2")
                        .type(DepositType.TERM)
                        .bankName("Dnipro Finance")
                        .country("Ukraine")
                        .depositor("Andrii Shevchenko")
                        .accountId("UA998877665544")
                        .amount(new BigDecimal("12000.00"))
                        .currency("USD")
                        .profitability(new BigDecimal("5.80"))
                        .timeConstraints(24)
                        .timeUnit("months")
                        .build(),
                Deposit.builder()
                        .id("dep3")
                        .type(DepositType.SETTLEMENT)
                        .bankName("Kyiv Mutual")
                        .country("Poland")
                        .depositor("Marta Kowalska")
                        .accountId("PL445566778899")
                        .amount(new BigDecimal("8900.00"))
                        .currency("EUR")
                        .profitability(new BigDecimal("1.20"))
                        .timeConstraints(6)
                        .timeUnit("months")
                        .build(),
                Deposit.builder()
                        .id("dep4")
                        .type(DepositType.ACCUMULATIVE)
                        .bankName("Danube Trust")
                        .country("Austria")
                        .depositor("Petro Melnyk")
                        .accountId("AT330044556677")
                        .amount(new BigDecimal("20500.00"))
                        .currency("EUR")
                        .profitability(new BigDecimal("4.40"))
                        .timeConstraints(36)
                        .timeUnit("months")
                        .build(),
                Deposit.builder()
                        .id("dep5")
                        .type(DepositType.METAL)
                        .bankName("Silver Reserve")
                        .country("Switzerland")
                        .depositor("Svitlana Horbunova")
                        .accountId("CH220033445566")
                        .amount(new BigDecimal("45000.00"))
                        .currency("USD")
                        .profitability(new BigDecimal("3.10"))
                        .timeConstraints(5)
                        .timeUnit("years")
                        .build(),
                Deposit.builder()
                        .id("dep6")
                        .type(DepositType.SAVINGS)
                        .bankName("Carpathian Savings")
                        .country("Ukraine")
                        .depositor("Dmytro Bondar")
                        .accountId("UA556677889900")
                        .amount(new BigDecimal("300000.00"))
                        .currency("UAH")
                        .profitability(new BigDecimal("9.25"))
                        .timeConstraints(18)
                        .timeUnit("months")
                        .build()
        );
    }
}

