package org.example.core;

import org.example.commands.PushNumberCommand;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorContextTest {

    private CalculatorContext ctx;

    @BeforeEach
    void setUp() {
        ctx = new CalculatorContext();
    }

    @Test
    void copyConstructorCopiesStackAndRegisters() {
        ctx.getStack().push(new BigDecimal("5"));
        ctx.getRegisters()[1] = new BigDecimal("10");
        CalculatorContext copy = new CalculatorContext(ctx);
        assertEquals(1, copy.getStack().size());
        assertEquals(new BigDecimal("5"), copy.getStack().peek());
        assertEquals(new BigDecimal("10"), copy.getRegisters()[1]);
    }

    @Test
    void restoreFromOverwritesState() {
        ctx.getStack().push(new BigDecimal("1"));
        CalculatorContext other = new CalculatorContext();
        other.getStack().push(new BigDecimal("99"));
        other.getStack().push(new BigDecimal("100"));
        ctx.restoreFrom(other);
        assertEquals(2, ctx.getStack().size());
        assertEquals(new BigDecimal("100"), ctx.getStack().peek());
    }

    @Test
    void getTopForDisplayLimitsToFour() {
        for (int i = 1; i <= 6; i++) {
            ctx.getStack().push(BigDecimal.valueOf(i));
        }
        List<BigDecimal> top = ctx.getTopForDisplay();
        assertEquals(4, top.size());
        assertEquals(new BigDecimal("6"), top.get(0));
        assertEquals(new BigDecimal("5"), top.get(1));
    }

    @Test
    void recordingFlag() {
        assertFalse(ctx.isRecording());
        ctx.setRecording(true);
        assertTrue(ctx.isRecording());
    }

    @Test
    void lastMessage() {
        ctx.setLastMessage("hello");
        assertEquals("hello", ctx.getLastMessage());
        ctx.setLastMessage(null);
        assertEquals("", ctx.getLastMessage());
    }
}
