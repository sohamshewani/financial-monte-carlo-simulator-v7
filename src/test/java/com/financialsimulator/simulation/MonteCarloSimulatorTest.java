package com.financialsimulator.simulation;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.financialsimulator.models.Portfolio;
import com.financialsimulator.utils.ValidationUtils;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class MonteCarloSimulatorTest {
    @Test
    public void testSimulate() {
        Portfolio portfolio = mock(Portfolio.class);
        MonteCarloSimulator simulator = new MonteCarloSimulator();

        simulator.simulate(portfolio, 5);

        verify(portfolio, Mockito.times(5)).getSecurities();
    }
}