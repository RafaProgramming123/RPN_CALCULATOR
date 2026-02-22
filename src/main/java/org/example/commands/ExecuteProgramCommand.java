package org.example.commands;

import org.example.core.CalculatorContext;
import org.example.core.RpnCalculatorEngine;

import java.util.List;


public class ExecuteProgramCommand implements Command {

    private final RpnCalculatorEngine engine;

    public ExecuteProgramCommand(RpnCalculatorEngine engine) {
        this.engine = engine;
    }

    @Override
    public void execute(CalculatorContext ctx) {
        engine.executeRecordedProgram();
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public String getName() {
        return "EXE";
    }
}
