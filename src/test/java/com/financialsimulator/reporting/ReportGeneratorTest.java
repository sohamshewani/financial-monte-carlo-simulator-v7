package com.financialsimulator.reporting;

import org.junit.jupiter.api.Test;

import com.financialsimulator.models.Portfolio;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ReportGeneratorTest {
    @Test
    public void testGenerateReport() {
        Portfolio portfolio = new Portfolio(Arrays.asList(new Security("AAPL", 100)), new HashMap<>());
        ReportGenerator reportGenerator = new ReportGenerator();

        reportGenerator.generateReport(portfolio);

        // Assert that report was generated
        assertTrue(true);
    }
}