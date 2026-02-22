package org.example.core;

import org.example.commands.Command;
import org.example.commands.ExecuteProgramCommand;
import org.example.commands.MacroCommand;
import org.example.commands.ProgToggleCommand;
import org.example.commands.RedoCommand;
import org.example.commands.UndoCommand;
import org.example.history.UndoRedoManager;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class RpnCalculatorEngine {

    private final CalculatorContext context;
    private final UndoRedoManager undoRedoManager;
    private final List<DisplayObserver> observers = new ArrayList<>();

    public RpnCalculatorEngine() {
        this.context = new CalculatorContext();
        this.undoRedoManager = new UndoRedoManager();
    }

    public CalculatorContext getContext() {
        return context;
    }

    public void addDisplayObserver(DisplayObserver observer) {
        if (observer != null) {
            observers.add(observer);
        }
    }

    public void execute(Command command) {
        if (command instanceof UndoCommand) {
            performUndo();
            notifyDisplay();
            return;
        }
        if (command instanceof RedoCommand) {
            performRedo();
            notifyDisplay();
            return;
        }

        if (command.isUndoable()) {
            undoRedoManager.saveForUndo(context);
            undoRedoManager.clearRedo();
        }

        command.execute(context);

        if (context.isRecording() && isRecordable(command)) {
            context.getProgramMemory().addStep(command);
        }

        notifyDisplay();
    }

    public void performUndo() {
        if (undoRedoManager.undo(context)) {
            context.setLastMessage("Undone");
        } else {
            context.setLastMessage("Nothing to undo");
        }
    }

    public void performRedo() {
        if (undoRedoManager.redo(context)) {
            context.setLastMessage("Redone");
        } else {
            context.setLastMessage("Nothing to redo");
        }
    }

    public void executeRecordedProgram() {
        var steps = context.getProgramMemory().getSteps();
        if (steps.isEmpty()) {
            context.setLastMessage("No program recorded");
            notifyDisplay();
            return;
        }
        undoRedoManager.saveForUndo(context);
        undoRedoManager.clearRedo();
        MacroCommand macro = new MacroCommand(new ArrayList<>(steps));
        macro.execute(context);
        context.setLastMessage("Executed " + steps.size() + " steps");
        notifyDisplay();
    }

    private boolean isRecordable(Command command) {
        if (command instanceof UndoCommand || command instanceof RedoCommand) {
            return false;
        }
        if (command instanceof ProgToggleCommand || command instanceof ExecuteProgramCommand) {
            return false;
        }
        return true;
    }

    private void notifyDisplay() {
        List<BigDecimal> top4 = context.getTopForDisplay();
        String modeLine = context.isRecording() ? "PROG " + context.getProgramMemory().size() + "/20" : "";
        String message = context.getLastMessage();
        for (DisplayObserver o : observers) {
            o.onDisplayUpdate(top4, modeLine, message);
        }
    }

    public boolean canUndo() {
        return undoRedoManager.canUndo();
    }

    public boolean canRedo() {
        return undoRedoManager.canRedo();
    }
}
