package com.financialsimulator.utils;

import com.financialsimulator.models.Portfolio;

public class ValidationUtils {
    public static void validatePortfolio(Portfolio portfolio) {
        if (portfolio.getSecurities().isEmpty()) {
            throw new IllegalArgumentException("Portfolio must contain at least one security.");
        }
    }
}