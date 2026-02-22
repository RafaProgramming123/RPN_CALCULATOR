package org.example.parser;

import org.example.commands.*;
import org.example.core.RpnCalculatorEngine;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class CommandFactory {

    private final RpnCalculatorEngine engine;

    public CommandFactory(RpnCalculatorEngine engine) {
        this.engine = engine;
    }

    public Command create(List<String> tokens) {
        if (tokens == null || tokens.isEmpty()) {
            return null;
        }
        String first = tokens.get(0).trim().toUpperCase();
        String second = tokens.size() > 1 ? tokens.get(1).trim() : null;

        switch (first) {
            case "+":
                return new BinaryOpCommand("+", BigDecimal::add);
            case "-":
                return new BinaryOpCommand("-", (a, b) -> a.subtract(b));
            case "*":
                return new BinaryOpCommand("*", BigDecimal::multiply);
            case "/":
                return new BinaryOpCommand("/", (a, b) -> a.divide(b, 20, RoundingMode.HALF_UP));
            case "CHS":
                return new ChsCommand();
            case "DROP":
                return new DropCommand();
            case "SWAP":
                return new SwapCommand();
            case "UNDO":
                return new UndoCommand(engine);
            case "REDO":
                return new RedoCommand(engine);
            case "PROG":
                return new ProgToggleCommand();
            case "EXE":
                return new ExecuteProgramCommand(engine);
            case "STO":
                return parseRegisterCommand(second, true);
            case "RCL":
                return parseRegisterCommand(second, false);
            default:
                return parseNumber(first);
        }
    }

    private Command parseRegisterCommand(String digit, boolean isStore) {
        int reg = parseRegisterIndex(digit);
        if (reg < 0) {
            return null;
        }
        return isStore ? new StoreCommand(reg) : new RecallCommand(reg);
    }

    private int parseRegisterIndex(String s) {
        if (s == null || s.length() != 1) {
            return -1;
        }
        char c = s.charAt(0);
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        return -1;
    }

    private Command parseNumber(String token) {
        try {
            return new PushNumberCommand(new BigDecimal(token));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
