package com.financialsimulator;

import com.financialsimulator.config.ConfigLoader;
import com.financialsimulator.models.Portfolio;
import com.financialsimulator.simulation.MonteCarloSimulator;
import com.financialsimulator.tax.TaxLossHarvesting;
import com.financialsimulator.reporting.ReportGenerator;
import com.financialsimulator.utils.ValidationUtils;
import com.financialsimulator.utils.FileUtils;

public class FinancialSimulator {
    public static void main(String[] args) {
        try {
            ConfigLoader configLoader = new ConfigLoader();
            Portfolio portfolio = configLoader.loadPortfolio();

            ValidationUtils.validatePortfolio(portfolio);

            MonteCarloSimulator simulator = new MonteCarloSimulator(portfolio);
            simulator.runSimulations();

            TaxLossHarvesting taxLossHarvesting = new TaxLossHarvesting(portfolio);
            taxLossHarvesting.executeTaxLossHarvesting();

            ReportGenerator reportGenerator = new ReportGenerator(portfolio);
            reportGenerator.generateReport();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}