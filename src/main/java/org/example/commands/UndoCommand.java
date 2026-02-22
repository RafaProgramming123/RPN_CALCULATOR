package org.example.commands;

import org.example.core.CalculatorContext;
import org.example.core.RpnCalculatorEngine;

public class UndoCommand implements Command {

    private final RpnCalculatorEngine engine;

    public UndoCommand(RpnCalculatorEngine engine) {
        this.engine = engine;
    }

    @Override
    public void execute(CalculatorContext ctx) {
        engine.performUndo();
    }

    @Override
    public boolean isUndoable() {
        return false;
    }

    @Override
    public String getName() {
        return "UNDO";
    }
}
