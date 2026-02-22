package org.example.commands;

import org.example.core.CalculatorContext;

import java.math.BigDecimal;
import java.util.Deque;

public class SwapCommand implements Command {

    @Override
    public void execute(CalculatorContext ctx) {
        Deque<BigDecimal> stack = ctx.getStack();
        if (stack.size() < 2) {
            ctx.setLastMessage("Need at least 2 values");
            return;
        }
        BigDecimal a = stack.pop();
        BigDecimal b = stack.pop();
        stack.push(a);
        stack.push(b);
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public String getName() {
        return "SWAP";
    }
}
