package org.example.ui;

import java.math.BigDecimal;
import java.util.List;

public interface CalculatorUI {

    void showDisplay(List<BigDecimal> top4, String modeLine, String message);

    String readInput();

    void showError(String error);
}
