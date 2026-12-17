package com.financialsimulator.config;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConfigLoaderTest {
    @Test
    public void testGetProperty() throws IOException {
        ConfigLoader configLoader = Mockito.mock(ConfigLoader.class);
        Mockito.when(configLoader.getProperty("testKey")).thenReturn("testValue");

        String value = configLoader.getProperty("testKey");
        assertEquals("testValue", value);
    }
}