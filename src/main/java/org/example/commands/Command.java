package org.example.commands;

import org.example.core.CalculatorContext;


public interface Command {

    void execute(CalculatorContext ctx);

    boolean isUndoable();

    String getName();
}
