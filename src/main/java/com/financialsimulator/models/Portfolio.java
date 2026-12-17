package com.financialsimulator.models;

import java.util.List;
import java.util.Map;

public class Portfolio {
    private final List<Security> securities;
    private final Map<String, Double> riskFactors;

    public Portfolio(List<Security> securities, Map<String, Double> riskFactors) {
        this.securities = securities;
        this.riskFactors = riskFactors;
    }

    public List<Security> getSecurities() {
        return securities;
    }

    public Map<String, Double> getRiskFactors() {
        return riskFactors;
    }
}