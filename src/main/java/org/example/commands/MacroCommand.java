package org.example.commands;

import org.example.core.CalculatorContext;

import java.util.ArrayList;
import java.util.List;

public class MacroCommand implements Command {

    private final List<Command> commands;

    public MacroCommand(List<Command> commands) {
        this.commands = new ArrayList<>(commands);
    }

    @Override
    public void execute(CalculatorContext ctx) {
        for (Command cmd : commands) {
            cmd.execute(ctx);
        }
    }

    @Override
    public boolean isUndoable() {
        return true;
    }

    @Override
    public String getName() {
        return "EXE";
    }

    public List<Command> getCommands() {
        return new ArrayList<>(commands);
    }
}
