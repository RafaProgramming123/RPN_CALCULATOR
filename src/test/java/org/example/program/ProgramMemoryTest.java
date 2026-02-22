package org.example.program;

import org.example.commands.PushNumberCommand;
import org.example.commands.Command;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProgramMemoryTest {

    private ProgramMemory memory;

    @BeforeEach
    void setUp() {
        memory = new ProgramMemory();
    }

    @Test
    void addAndGetSteps() {
        memory.addStep(new PushNumberCommand(BigDecimal.ONE));
        memory.addStep(new PushNumberCommand(new BigDecimal("2")));
        List<Command> steps = memory.getSteps();
        assertEquals(2, steps.size());
        assertEquals(2, memory.size());
    }

    @Test
    void clear() {
        memory.addStep(new PushNumberCommand(BigDecimal.ONE));
        memory.clear();
        assertTrue(memory.getSteps().isEmpty());
        assertEquals(0, memory.size());
    }

    @Test
    void maxSteps() {
        for (int i = 0; i < ProgramMemory.MAX_STEPS; i++) {
            memory.addStep(new PushNumberCommand(BigDecimal.valueOf(i)));
        }
        assertTrue(memory.isFull());
        assertEquals(ProgramMemory.MAX_STEPS, memory.size());
        memory.addStep(new PushNumberCommand(BigDecimal.valueOf(99)));
        assertEquals(ProgramMemory.MAX_STEPS, memory.size());
    }

    @Test
    void copyConstructor() {
        memory.addStep(new PushNumberCommand(BigDecimal.ONE));
        ProgramMemory copy = new ProgramMemory(memory);
        assertEquals(1, copy.size());
        memory.clear();
        assertEquals(1, copy.size());
    }

    @Test
    void restoreFrom() {
        memory.addStep(new PushNumberCommand(BigDecimal.ONE));
        ProgramMemory other = new ProgramMemory();
        other.addStep(new PushNumberCommand(new BigDecimal("5")));
        other.addStep(new PushNumberCommand(new BigDecimal("6")));
        memory.restoreFrom(other);
        assertEquals(2, memory.size());
    }
}
