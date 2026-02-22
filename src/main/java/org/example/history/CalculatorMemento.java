package org.example.history;

import org.example.core.CalculatorContext;

public class CalculatorMemento {

    private final CalculatorContext state;

    public CalculatorMemento(CalculatorContext ctx) {
        this.state = new CalculatorContext(ctx);
    }

    public CalculatorContext getState() {
        return state;
    }
}
