package org.example.ui;

import org.example.core.DisplayObserver;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ConsoleCalculatorUI implements CalculatorUI, DisplayObserver {

    private final Scanner scanner;
    private static final String EXIT_CMD = "QUIT";

    public ConsoleCalculatorUI(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void showDisplay(List<BigDecimal> top4, String modeLine, String message) {
        System.out.println("-------------------------------------------");
        if (modeLine != null && !modeLine.isEmpty()) {
            System.out.println("  [" + modeLine + "]");
        }
        if (top4 != null && !top4.isEmpty()) {
            int i = 0;
            for (BigDecimal v : top4) {
                System.out.println("  " + (i + 1) + ": " + v.toPlainString());
                i++;
            }
        } else {
            System.out.println("  (stack empty)");
        }
        if (message != null && !message.isEmpty()) {
            System.out.println("  >> " + message);
        }
        System.out.println("-------------------------------------------");
        System.out.print("> ");
    }

    @Override
    public String readInput() {
        if (!scanner.hasNextLine()) {
            return null;
        }
        String line = scanner.nextLine();
        if (line == null || line.trim().equalsIgnoreCase(EXIT_CMD)) {
            return null;
        }
        return line.trim();
    }

    @Override
    public void showError(String error) {
        if (error != null && !error.isEmpty()) {
            System.out.println("Error: " + error);
        }
    }

    @Override
    public void onDisplayUpdate(List<BigDecimal> top4, String modeLine, String message) {
        showDisplay(top4, modeLine, message);
    }
}
