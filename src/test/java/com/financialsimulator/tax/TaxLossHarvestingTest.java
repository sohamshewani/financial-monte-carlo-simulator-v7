package com.financialsimulator.tax;

import org.junit.jupiter.api.Test;

import com.financialsimulator.models.Portfolio;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TaxLossHarvestingTest {
    @Test
    public void testApplyTaxLossHarvesting() {
        Portfolio portfolio = new Portfolio(Arrays.asList(new Security("AAPL", 100)), new HashMap<>());
        TaxLossHarvesting taxLossHarvesting = new TaxLossHarvesting();

        taxLossHarvesting.applyTaxLossHarvesting(portfolio);

        // Assert that tax loss harvesting was applied
        assertTrue(portfolio.getSecurities().isEmpty());
    }
}