package org.example;

import org.example.core.CalculatorContext;
import org.example.core.RpnCalculatorEngine;
import org.example.parser.CommandFactory;
import org.example.parser.InputParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RpnCalculatorEngineTest {

    private RpnCalculatorEngine engine;
    private InputParser parser;

    @BeforeEach
    void setUp() {
        engine = new RpnCalculatorEngine();
        CommandFactory factory = new CommandFactory(engine);
        parser = new InputParser(factory);
    }

    private void run(String line) {
        for (var cmd : parser.parseLine(line)) {
            engine.execute(cmd);
        }
    }

    private List<BigDecimal> top() {
        return engine.getContext().getTopForDisplay();
    }

    private BigDecimal peek() {
        return engine.getContext().getStack().peek();
    }

    @Test
    void pushAndAdd() {
        run("5 3 +");
        assertEquals(1, top().size());
        assertEquals(new BigDecimal("8"), peek());
    }

    @Test
    void subtractMultiplyDivide() {
        run("10 3 -");
        assertEquals(new BigDecimal("7"), peek());
        run("2 *");
        assertEquals(new BigDecimal("14"), peek());
        run("7 /");
        assertEquals(0, new BigDecimal("2").compareTo(peek()));
    }

    @Test
    void chs() {
        run("5 CHS");
        assertEquals(new BigDecimal("-5"), peek());
        run("CHS");
        assertEquals(new BigDecimal("5"), peek());
    }

    @Test
    void drop() {
        run("1 2 3 DROP");
        assertEquals(2, top().size());
        assertEquals(new BigDecimal("2"), peek());
        run("DROP DROP");
        assertTrue(engine.getContext().getStack().isEmpty());
    }

    @Test
    void swap() {
        run("1 2 SWAP");
        assertEquals(new BigDecimal("1"), peek());
        run("SWAP");
        assertEquals(new BigDecimal("2"), peek());
    }

    @Test
    void stoRcl() {
        run("100 STO 0");
        run("200 STO 1");
        run("RCL 0");
        assertEquals(new BigDecimal("100"), peek());
        run("RCL 1");
        assertEquals(new BigDecimal("200"), peek());
        run("DROP");
        assertEquals(new BigDecimal("100"), peek());
    }

    @Test
    void undoRedo() {
        run("5 3 +");
        assertEquals(new BigDecimal("8"), peek());
        run("UNDO");
        assertEquals(2, top().size());
        assertEquals(new BigDecimal("3"), peek());
        run("REDO");
        assertEquals(1, top().size());
        assertEquals(new BigDecimal("8"), peek());
    }

    @Test
    void undoMultipleLevels() {
        run("1");
        run("2");
        run("3");
        run("UNDO");
        assertEquals(2, top().size());
        run("UNDO");
        assertEquals(1, top().size());
        run("UNDO");
        assertTrue(engine.getContext().getStack().isEmpty());
        run("REDO");
        run("REDO");
        run("REDO");
        assertEquals(3, top().size());
        assertEquals(new BigDecimal("3"), peek());
    }

    @Test
    void progAndExe() {
        run("PROG");
        assertTrue(engine.getContext().isRecording());
        run("2 3 +");
        run("4 *");
        run("PROG");
        assertFalse(engine.getContext().isRecording());
        run("EXE");
        assertEquals(new BigDecimal("20"), peek());
    }

    @Test
    void exeWithoutProgramShowsMessage() {
        run("EXE");
        assertEquals("No program recorded", engine.getContext().getLastMessage());
    }

    @Test
    void displayShowsTop4() {
        run("10 20 30 40 50");
        List<BigDecimal> top = top();
        assertEquals(4, top.size());
        assertEquals(new BigDecimal("50"), top.get(0));
        assertEquals(new BigDecimal("40"), top.get(1));
        assertEquals(new BigDecimal("30"), top.get(2));
        assertEquals(new BigDecimal("20"), top.get(3));
    }

    @Test
    void fullRpnSequence() {
        run("5 3 + 2 *");
        assertEquals(new BigDecimal("16"), peek());
        run("CHS");
        assertEquals(new BigDecimal("-16"), peek());
        run("10 STO 0");
        run("RCL 0");
        assertEquals(3, top().size());
        assertEquals(new BigDecimal("10"), peek());
    }
}
