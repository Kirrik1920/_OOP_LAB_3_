package org.example.bank.service;

import org.example.bank.comparator.DepositComparators;
import org.example.bank.model.Deposit;
import org.example.bank.parser.DomDepositParser;
import org.example.bank.util.SampleDeposits;
import org.example.bank.util.TestResources;
import org.example.bank.validation.BankXmlValidator.ValidationResult;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class BankServiceTest {

    private final byte[] xml = TestResources.readBytes("bank.xml");
    private final byte[] xsd = TestResources.readBytes("bank.xsd");

    @Test
    void validatesXmlBeforeParsing() {
        BankService service = new BankService(xml, xsd);
        ValidationResult result = service.validate();
        assertThat(result.valid()).isTrue();
    }

    @Test
    void parsesAndSortsDeposits() throws Exception {
        BankService service = new BankService(xml, xsd);
        List<Deposit> deposits = service.parse(new DomDepositParser());
        assertThat(deposits).containsExactlyElementsOf(SampleDeposits.expectedDeposits());

        List<Deposit> sorted = service.sort(deposits, DepositComparators.byAmountDescending());
        assertThat(sorted.getFirst().getId()).isEqualTo("dep6");
    }
}

