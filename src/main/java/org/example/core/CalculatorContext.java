package org.example.core;

import org.example.program.ProgramMemory;

import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.stream.Collectors;

public class CalculatorContext {

    private static final int REGISTER_COUNT = 10;
    private static final int DISPLAY_DEPTH = 4;

    private final Deque<BigDecimal> stack;
    private final BigDecimal[] registers;
    private final ProgramMemory programMemory;
    private boolean recording;
    private String lastMessage;

    public CalculatorContext() {
        this.stack = new ArrayDeque<>();
        this.registers = new BigDecimal[REGISTER_COUNT];
        this.programMemory = new ProgramMemory();
        this.recording = false;
        this.lastMessage = "";
    }

    public CalculatorContext(CalculatorContext other) {
        this.stack = new ArrayDeque<>(other.stack);
        this.registers = other.registers.clone();
        this.programMemory = new ProgramMemory(other.programMemory);
        this.recording = other.recording;
        this.lastMessage = other.lastMessage;
    }

    public Deque<BigDecimal> getStack() {
        return stack;
    }

    public BigDecimal[] getRegisters() {
        return registers;
    }

    public ProgramMemory getProgramMemory() {
        return programMemory;
    }

    public boolean isRecording() {
        return recording;
    }

    public void setRecording(boolean recording) {
        this.recording = recording;
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public void setLastMessage(String lastMessage) {
        this.lastMessage = lastMessage == null ? "" : lastMessage;
    }

    public List<BigDecimal> getTopForDisplay() {
        return stack.stream().limit(DISPLAY_DEPTH).collect(Collectors.toList());
    }

    public void restoreFrom(CalculatorContext snapshot) {
        stack.clear();
        stack.addAll(snapshot.stack);
        System.arraycopy(snapshot.registers, 0, registers, 0, REGISTER_COUNT);
        programMemory.restoreFrom(snapshot.programMemory);
        recording = snapshot.recording;
        lastMessage = snapshot.lastMessage;
    }
}
