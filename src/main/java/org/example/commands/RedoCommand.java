package org.example.commands;

import org.example.core.CalculatorContext;
import org.example.core.RpnCalculatorEngine;

public class RedoCommand implements Command {

    private final RpnCalculatorEngine engine;

    public RedoCommand(RpnCalculatorEngine engine) {
        this.engine = engine;
    }

    @Override
    public void execute(CalculatorContext ctx) {
        engine.performRedo();
    }

    @Override
    public boolean isUndoable() {
        return false;
    }

    @Override
    public String getName() {
        return "REDO";
    }
}
