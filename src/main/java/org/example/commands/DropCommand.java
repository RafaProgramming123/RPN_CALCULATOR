package org.example.commands;

import org.example.core.CalculatorContext;

import java.math.BigDecimal;
import java.util.Deque;

public class DropCommand implements Command {

    @Override
    public void execute(CalculatorContext ctx) {
        Deque<BigDecimal> stack = ctx.getStack();
        if (stack.isEmpty()) {
            ctx.setLastMessage("Stack empty");
            return;
        }
        stack.pop();
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public String getName() {
        return "DROP";
    }
}
