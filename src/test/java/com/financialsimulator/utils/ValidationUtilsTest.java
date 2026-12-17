package com.financialsimulator.utils;

import org.junit.jupiter.api.Test;

import com.financialsimulator.models.Portfolio;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class ValidationUtilsTest {
    @Test
    public void testValidatePortfolio() {
        Portfolio portfolio = new Portfolio(Arrays.asList(new Security("AAPL", 100)), new HashMap<>());

        // No exception should be thrown
        ValidationUtils.validatePortfolio(portfolio);
    }
}