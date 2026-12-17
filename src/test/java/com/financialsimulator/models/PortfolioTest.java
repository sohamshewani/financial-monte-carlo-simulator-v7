package com.financialsimulator.models;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PortfolioTest {
    @Test
    public void testPortfolio() {
        List<Security> securities = Arrays.asList(new Security("AAPL", 100), new Security("GOOGL", 50));
        Map<String, Double> riskFactors = new HashMap<>();
        riskFactors.put("riskFactor1", 0.5);
        riskFactors.put("riskFactor2", 0.7);

        Portfolio portfolio = new Portfolio(securities, riskFactors);

        assertEquals(securities, portfolio.getSecurities());
        assertEquals(riskFactors, portfolio.getRiskFactors());
    }
}