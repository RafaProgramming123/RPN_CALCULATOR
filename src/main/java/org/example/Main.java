package org.example;

import org.example.core.RpnCalculatorEngine;
import org.example.parser.CommandFactory;
import org.example.parser.InputParser;
import org.example.ui.CalculatorUI;
import org.example.ui.ConsoleCalculatorUI;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RpnCalculatorEngine engine = new RpnCalculatorEngine();
        CommandFactory factory = new CommandFactory(engine);
        InputParser parser = new InputParser(factory);
        CalculatorUI ui = new ConsoleCalculatorUI(scanner);

        engine.addDisplayObserver((top4, modeLine, message) -> ui.showDisplay(top4, modeLine, message));

        ui.showDisplay(
            engine.getContext().getTopForDisplay(),
            "",
            "RPN Calculator. Commands: + - * / CHS DROP SWAP STO n RCL n UNDO REDO PROG EXE. QUIT to exit."
        );

        while (true) {
            String line = ui.readInput();
            if (line == null || line.isEmpty()) {
                break;
            }
            var commands = parser.parseLine(line);
            for (var cmd : commands) {
                engine.execute(cmd);
            }
        }
        scanner.close();
        System.out.println("Goodbye.");
    }
}
