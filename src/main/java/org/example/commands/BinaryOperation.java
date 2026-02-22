package org.example.commands;

import java.math.BigDecimal;


@FunctionalInterface
public interface BinaryOperation {

    BigDecimal apply(BigDecimal a, BigDecimal b);
}
