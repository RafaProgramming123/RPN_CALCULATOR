package org.example.history;

import org.example.core.CalculatorContext;

import java.util.ArrayDeque;
import java.util.Deque;

public class UndoRedoManager {

    private final Deque<CalculatorMemento> undoStack;
    private final Deque<CalculatorMemento> redoStack;

    public UndoRedoManager() {
        this.undoStack = new ArrayDeque<>();
        this.redoStack = new ArrayDeque<>();
    }

    public void saveForUndo(CalculatorContext ctx) {
        undoStack.push(new CalculatorMemento(ctx));
    }

    public boolean undo(CalculatorContext ctx) {
        if (undoStack.isEmpty()) {
            return false;
        }
        redoStack.push(new CalculatorMemento(ctx));
        CalculatorMemento m = undoStack.pop();
        ctx.restoreFrom(m.getState());
        return true;
    }

    public boolean redo(CalculatorContext ctx) {
        if (redoStack.isEmpty()) {
            return false;
        }
        undoStack.push(new CalculatorMemento(ctx));
        CalculatorMemento m = redoStack.pop();
        ctx.restoreFrom(m.getState());
        return true;
    }

    public void clearRedo() {
        redoStack.clear();
    }

    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }
}
