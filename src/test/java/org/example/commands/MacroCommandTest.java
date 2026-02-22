package org.example.commands;

import org.example.core.CalculatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MacroCommandTest {

    private CalculatorContext ctx;

    @BeforeEach
    void setUp() {
        ctx = new CalculatorContext();
    }

    @Test
    void executeRunsAllCommandsInOrder() {
        List<Command> steps = List.of(
            new PushNumberCommand(new BigDecimal("2")),
            new PushNumberCommand(new BigDecimal("3")),
            new BinaryOpCommand("+", BigDecimal::add),
            new PushNumberCommand(new BigDecimal("4")),
            new BinaryOpCommand("*", BigDecimal::multiply)
        );
        MacroCommand macro = new MacroCommand(steps);
        macro.execute(ctx);
        assertEquals(new BigDecimal("20"), ctx.getStack().peek());
    }

    @Test
    void macroIsUndoable() {
        assertTrue(new MacroCommand(List.of()).isUndoable());
    }

    @Test
    void getNameReturnsExe() {
        assertEquals("EXE", new MacroCommand(List.of()).getName());
    }
}
