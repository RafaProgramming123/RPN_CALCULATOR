package org.example.commands;

import org.example.core.CalculatorContext;

import java.math.BigDecimal;
import java.util.Deque;

public class StoreCommand implements Command {

    private final int registerIndex;

    public StoreCommand(int registerIndex) {
        if (registerIndex < 0 || registerIndex > 9) {
            throw new IllegalArgumentException("Register must be 0-9");
        }
        this.registerIndex = registerIndex;
    }

    @Override
    public void execute(CalculatorContext ctx) {
        Deque<BigDecimal> stack = ctx.getStack();
        if (stack.isEmpty()) {
            ctx.setLastMessage("Stack empty");
            return;
        }
        ctx.getRegisters()[registerIndex] = stack.peek();
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public String getName() {
        return "STO " + registerIndex;
    }
}
