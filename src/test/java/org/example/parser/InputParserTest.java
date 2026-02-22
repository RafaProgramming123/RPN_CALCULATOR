package org.example.parser;

import org.example.commands.*;
import org.example.core.RpnCalculatorEngine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InputParserTest {

    private InputParser parser;

    @BeforeEach
    void setUp() {
        RpnCalculatorEngine engine = new RpnCalculatorEngine();
        parser = new InputParser(new CommandFactory(engine));
    }

    @Test
    void parseNumber() {
        List<Command> cmds = parser.parseLine("42");
        assertEquals(1, cmds.size());
        assertTrue(cmds.get(0) instanceof PushNumberCommand);
        assertEquals(new BigDecimal("42"), ((PushNumberCommand) cmds.get(0)).getValue());
    }

    @Test
    void parseDecimalNumber() {
        List<Command> cmds = parser.parseLine("3.14");
        assertEquals(1, cmds.size());
        assertEquals(new BigDecimal("3.14"), ((PushNumberCommand) cmds.get(0)).getValue());
    }

    @Test
    void parseArithmeticOps() {
        List<Command> cmds = parser.parseLine("1 2 + - * /");
        assertEquals(6, cmds.size());
        assertTrue(cmds.get(2) instanceof BinaryOpCommand);
        assertEquals("+", cmds.get(2).getName());
        assertEquals("-", cmds.get(3).getName());
        assertEquals("*", cmds.get(4).getName());
        assertEquals("/", cmds.get(5).getName());
    }

    @Test
    void parseStackOps() {
        List<Command> cmds = parser.parseLine("CHS DROP SWAP");
        assertEquals(3, cmds.size());
        assertTrue(cmds.get(0) instanceof ChsCommand);
        assertTrue(cmds.get(1) instanceof DropCommand);
        assertTrue(cmds.get(2) instanceof SwapCommand);
    }

    @Test
    void parseStoRcl() {
        List<Command> cmds = parser.parseLine("STO 3 RCL 7");
        assertEquals(2, cmds.size());
        assertTrue(cmds.get(0) instanceof StoreCommand);
        assertTrue(cmds.get(1) instanceof RecallCommand);
    }

    @Test
    void parseProgExe() {
        List<Command> cmds = parser.parseLine("PROG EXE");
        assertEquals(2, cmds.size());
        assertTrue(cmds.get(0) instanceof ProgToggleCommand);
        assertTrue(cmds.get(1) instanceof ExecuteProgramCommand);
    }

    @Test
    void parseEmptyOrBlankReturnsEmpty() {
        assertTrue(parser.parseLine("").isEmpty());
        assertTrue(parser.parseLine("   ").isEmpty());
        assertTrue(parser.parseLine(null).isEmpty());
    }

    @Test
    void parseCaseInsensitive() {
        List<Command> cmds = parser.parseLine("drop swap chs sto 1 rcl 1");
        assertEquals(5, cmds.size());
        assertTrue(cmds.get(0) instanceof DropCommand);
        assertTrue(cmds.get(1) instanceof SwapCommand);
        assertTrue(cmds.get(2) instanceof ChsCommand);
        assertTrue(cmds.get(3) instanceof StoreCommand);
        assertTrue(cmds.get(4) instanceof RecallCommand);
    }
}
