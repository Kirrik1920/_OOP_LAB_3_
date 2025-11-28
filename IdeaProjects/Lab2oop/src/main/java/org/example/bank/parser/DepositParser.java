package org.example.bank.parser;

import org.example.bank.model.Deposit;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Generic contract for XML deposit parsers.
 */
public interface DepositParser {

    List<Deposit> parse(InputStream inputStream) throws Exception;

    default List<Deposit> parse(Path path) throws Exception {
        try (InputStream inputStream = Files.newInputStream(path)) {
            return parse(inputStream);
        }
    }
}

