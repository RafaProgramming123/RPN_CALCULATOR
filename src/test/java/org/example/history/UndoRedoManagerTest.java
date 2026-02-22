package org.example.history;

import org.example.core.CalculatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class UndoRedoManagerTest {

    private CalculatorContext ctx;
    private UndoRedoManager manager;

    @BeforeEach
    void setUp() {
        ctx = new CalculatorContext();
        manager = new UndoRedoManager();
    }

    @Test
    void saveAndUndo() {
        ctx.getStack().push(new BigDecimal("5"));
        manager.saveForUndo(ctx);
        ctx.getStack().push(new BigDecimal("3"));
        assertTrue(manager.undo(ctx));
        assertEquals(1, ctx.getStack().size());
        assertEquals(new BigDecimal("5"), ctx.getStack().peek());
    }

    @Test
    void undoWhenEmptyReturnsFalse() {
        assertFalse(manager.undo(ctx));
    }

    @Test
    void redoAfterUndo() {
        ctx.getStack().push(new BigDecimal("7"));
        manager.saveForUndo(ctx);
        ctx.getStack().push(new BigDecimal("9"));
        manager.undo(ctx);
        assertTrue(manager.redo(ctx));
        assertEquals(2, ctx.getStack().size());
        assertEquals(new BigDecimal("9"), ctx.getStack().peek());
    }

    @Test
    void redoWhenEmptyReturnsFalse() {
        assertFalse(manager.redo(ctx));
    }

    @Test
    void clearRedoClearsRedoStack() {
        ctx.getStack().push(new BigDecimal("1"));
        manager.saveForUndo(ctx);
        ctx.getStack().push(new BigDecimal("2"));
        manager.undo(ctx);
        assertTrue(manager.canRedo());
        manager.clearRedo();
        assertFalse(manager.canRedo());
        assertFalse(manager.redo(ctx));
    }

    @Test
    void canUndoCanRedo() {
        assertFalse(manager.canUndo());
        assertFalse(manager.canRedo());
        ctx.getStack().push(BigDecimal.ONE);
        manager.saveForUndo(ctx);
        assertTrue(manager.canUndo());
        manager.undo(ctx);
        assertTrue(manager.canRedo());
    }
}
