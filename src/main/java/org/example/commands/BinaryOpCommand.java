package org.example.commands;

import org.example.core.CalculatorContext;

import java.math.BigDecimal;
import java.util.Deque;


public class BinaryOpCommand implements Command {

    private final String name;
    private final BinaryOperation operation;

    public BinaryOpCommand(String name, BinaryOperation operation) {
        this.name = name;
        this.operation = operation;
    }

    @Override
    public void execute(CalculatorContext ctx) {
        Deque<BigDecimal> stack = ctx.getStack();
        if (stack.size() < 2) {
            ctx.setLastMessage("Need at least 2 values");
            return;
        }
        BigDecimal b = stack.pop();
        BigDecimal a = stack.pop();
        try {
            stack.push(operation.apply(a, b));
        } catch (ArithmeticException e) {
            stack.push(a);
            stack.push(b);
            ctx.setLastMessage(e.getMessage());
        }
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public String getName() {
        return name;
    }
}
