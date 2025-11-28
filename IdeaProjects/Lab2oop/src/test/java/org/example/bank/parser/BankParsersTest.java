package org.example.bank.parser;

import org.example.bank.comparator.DepositComparators;
import org.example.bank.model.Deposit;
import org.example.bank.util.SampleDeposits;
import org.example.bank.util.TestResources;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class BankParsersTest {

    private final byte[] xmlContent = TestResources.readBytes("bank.xml");
    private final List<Deposit> expectedDeposits = SampleDeposits.expectedDeposits();

    @Test
    void domParserProducesExpectedModel() throws Exception {
        assertThat(parse(new DomDepositParser())).containsExactlyElementsOf(expectedDeposits);
    }

    @Test
    void saxParserProducesExpectedModel() throws Exception {
        assertThat(parse(new SaxDepositParser())).containsExactlyElementsOf(expectedDeposits);
    }

    @Test
    void staxParserProducesExpectedModel() throws Exception {
        assertThat(parse(new StaxDepositParser())).containsExactlyElementsOf(expectedDeposits);
    }

    @Test
    void comparatorsSortByProfitability() throws Exception {
        List<Deposit> sorted = parse(new DomDepositParser()).stream()
                .sorted(DepositComparators.byProfitabilityDescending())
                .toList();

        assertThat(sorted.getFirst().getId()).isEqualTo("dep6");
        assertThat(sorted.getLast().getId()).isEqualTo("dep3");
    }

    private List<Deposit> parse(DepositParser parser) throws Exception {
        try (ByteArrayInputStream stream = new ByteArrayInputStream(xmlContent)) {
            return parser.parse(stream);
        }
    }
}

