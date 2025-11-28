package org.example.bank.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Immutable representation of a bank deposit entry.
 */
public final class Deposit {

    private final String id;
    private final String bankName;
    private final String country;
    private final DepositType type;
    private final String depositor;
    private final String accountId;
    private final BigDecimal amount;
    private final String currency;
    private final BigDecimal profitability;
    private final int timeConstraints;
    private final String timeUnit;

    private Deposit(Builder builder) {
        this.id = builder.id;
        this.bankName = builder.bankName;
        this.country = builder.country;
        this.type = builder.type;
        this.depositor = builder.depositor;
        this.accountId = builder.accountId;
        this.amount = builder.amount;
        this.currency = builder.currency;
        this.profitability = builder.profitability;
        this.timeConstraints = builder.timeConstraints;
        this.timeUnit = builder.timeUnit;
    }

    public String getId() {
        return id;
    }

    public String getBankName() {
        return bankName;
    }

    public String getCountry() {
        return country;
    }

    public DepositType getType() {
        return type;
    }

    public String getDepositor() {
        return depositor;
    }

    public String getAccountId() {
        return accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public BigDecimal getProfitability() {
        return profitability;
    }

    public int getTimeConstraints() {
        return timeConstraints;
    }

    public String getTimeUnit() {
        return timeUnit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Deposit deposit = (Deposit) o;
        return timeConstraints == deposit.timeConstraints
                && Objects.equals(id, deposit.id)
                && Objects.equals(bankName, deposit.bankName)
                && Objects.equals(country, deposit.country)
                && type == deposit.type
                && Objects.equals(depositor, deposit.depositor)
                && Objects.equals(accountId, deposit.accountId)
                && Objects.equals(amount, deposit.amount)
                && Objects.equals(currency, deposit.currency)
                && Objects.equals(profitability, deposit.profitability)
                && Objects.equals(timeUnit, deposit.timeUnit);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, bankName, country, type, depositor, accountId, amount, currency, profitability, timeConstraints, timeUnit);
    }

    @Override
    public String toString() {
        return "Deposit{" +
                "id='" + id + '\'' +
                ", bankName='" + bankName + '\'' +
                ", country='" + country + '\'' +
                ", type=" + type +
                ", depositor='" + depositor + '\'' +
                ", accountId='" + accountId + '\'' +
                ", amount=" + amount +
                ", currency='" + currency + '\'' +
                ", profitability=" + profitability +
                ", timeConstraints=" + timeConstraints +
                ", timeUnit='" + timeUnit + '\'' +
                '}';
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String id;
        private String bankName;
        private String country;
        private DepositType type;
        private String depositor;
        private String accountId;
        private BigDecimal amount;
        private String currency;
        private BigDecimal profitability;
        private int timeConstraints;
        private String timeUnit;

        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder bankName(String bankName) {
            this.bankName = bankName;
            return this;
        }

        public Builder country(String country) {
            this.country = country;
            return this;
        }

        public Builder type(DepositType type) {
            this.type = type;
            return this;
        }

        public Builder depositor(String depositor) {
            this.depositor = depositor;
            return this;
        }

        public Builder accountId(String accountId) {
            this.accountId = accountId;
            return this;
        }

        public Builder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        public Builder profitability(BigDecimal profitability) {
            this.profitability = profitability;
            return this;
        }

        public Builder timeConstraints(int timeConstraints) {
            this.timeConstraints = timeConstraints;
            return this;
        }

        public Builder timeUnit(String timeUnit) {
            this.timeUnit = timeUnit;
            return this;
        }

        public Deposit build() {
            Objects.requireNonNull(id, "id is required");
            Objects.requireNonNull(bankName, "bankName is required");
            Objects.requireNonNull(country, "country is required");
            Objects.requireNonNull(type, "type is required");
            Objects.requireNonNull(depositor, "depositor is required");
            Objects.requireNonNull(accountId, "accountId is required");
            Objects.requireNonNull(amount, "amount is required");
            Objects.requireNonNull(currency, "currency is required");
            Objects.requireNonNull(profitability, "profitability is required");
            Objects.requireNonNull(timeUnit, "timeUnit is required");
            return new Deposit(this);
        }
    }
}

