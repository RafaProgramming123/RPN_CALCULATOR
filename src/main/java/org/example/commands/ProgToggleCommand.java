package org.example.commands;

import org.example.core.CalculatorContext;

public class ProgToggleCommand implements Command {

    @Override
    public void execute(CalculatorContext ctx) {
        ctx.setRecording(!ctx.isRecording());
        if (ctx.isRecording()) {
            ctx.getProgramMemory().clear();
            ctx.setLastMessage("Recording...");
        } else {
            ctx.setLastMessage("Stopped. Steps: " + ctx.getProgramMemory().size());
        }
    }

    @Override
    public boolean isUndoable() {
        return false;
    }

    @Override
    public String getName() {
        return "PROG";
    }
}
