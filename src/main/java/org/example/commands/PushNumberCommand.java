package org.example.commands;

import org.example.core.CalculatorContext;

import java.math.BigDecimal;

public class PushNumberCommand implements Command {

    private final BigDecimal value;

    public PushNumberCommand(BigDecimal value) {
        this.value = value;
    }

    @Override
    public void execute(CalculatorContext ctx) {
        ctx.getStack().push(value);
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public String getName() {
        return value.toPlainString();
    }

    public BigDecimal getValue() {
        return value;
    }
}
