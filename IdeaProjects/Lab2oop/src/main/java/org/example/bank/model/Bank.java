package org.example.bank.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Container for a collection of deposits parsed from XML.
 */
public final class Bank {

    private final String name;
    private final String country;
    private final List<Deposit> deposits;

    public Bank(String name, String country, List<Deposit> deposits) {
        this.name = Objects.requireNonNull(name, "name is required");
        this.country = Objects.requireNonNull(country, "country is required");
        this.deposits = List.copyOf(Objects.requireNonNull(deposits, "deposits are required"));
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public List<Deposit> getDeposits() {
        return Collections.unmodifiableList(deposits);
    }
}

