package org.example.commands;

import org.example.core.CalculatorContext;

import java.math.BigDecimal;
import java.util.Deque;

public class ChsCommand implements Command {

    @Override
    public void execute(CalculatorContext ctx) {
        Deque<BigDecimal> stack = ctx.getStack();
        if (stack.isEmpty()) {
            ctx.setLastMessage("Stack empty");
            return;
        }
        stack.push(stack.pop().negate());
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public String getName() {
        return "CHS";
    }
}
