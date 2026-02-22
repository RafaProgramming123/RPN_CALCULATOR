package org.example.program;

import org.example.commands.Command;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class ProgramMemory {

    public static final int MAX_STEPS = 20;

    private final List<Command> steps;

    public ProgramMemory() {
        this.steps = new ArrayList<>();
    }

    public ProgramMemory(ProgramMemory other) {
        this.steps = new ArrayList<>(other.steps);
    }

    public void addStep(Command command) {
        if (steps.size() < MAX_STEPS && command != null) {
            steps.add(command);
        }
    }

    public void clear() {
        steps.clear();
    }

    public List<Command> getSteps() {
        return Collections.unmodifiableList(steps);
    }

    public boolean isFull() {
        return steps.size() >= MAX_STEPS;
    }

    public int size() {
        return steps.size();
    }

    public void restoreFrom(ProgramMemory other) {
        steps.clear();
        steps.addAll(other.steps);
    }
}
