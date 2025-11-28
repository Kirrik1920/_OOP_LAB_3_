package org.example.bank.util;

import java.io.IOException;
import java.io.InputStream;

public final class TestResources {

    private TestResources() {
    }

    public static byte[] readBytes(String resource) {
        try (InputStream stream = open(resource)) {
            return stream.readAllBytes();
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read resource: " + resource, e);
        }
    }

    public static InputStream open(String resource) {
        InputStream stream = Thread.currentThread().getContextClassLoader().getResourceAsStream(resource);
        if (stream == null) {
            throw new IllegalArgumentException("Resource not found: " + resource);
        }
        return stream;
    }
}

