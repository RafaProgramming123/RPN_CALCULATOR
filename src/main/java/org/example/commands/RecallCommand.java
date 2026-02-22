package org.example.commands;

import org.example.core.CalculatorContext;

import java.math.BigDecimal;

public class RecallCommand implements Command {

    private final int registerIndex;

    public RecallCommand(int registerIndex) {
        if (registerIndex < 0 || registerIndex > 9) {
            throw new IllegalArgumentException("Register must be 0-9");
        }
        this.registerIndex = registerIndex;
    }

    @Override
    public void execute(CalculatorContext ctx) {
        BigDecimal value = ctx.getRegisters()[registerIndex];
        if (value == null) {
            ctx.setLastMessage("Register " + registerIndex + " empty");
            return;
        }
        ctx.getStack().push(value);
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public String getName() {
        return "RCL " + registerIndex;
    }
}
