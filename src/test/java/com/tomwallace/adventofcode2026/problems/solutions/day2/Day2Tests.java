package com.tomwallace.adventofcode2026.problems.solutions.day2;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day2Tests {

    @ParameterizedTest
    @CsvSource({"0,o,1","0,r,6"})
    public void executeInstruction(Integer currentPointer, char inst, Integer expected) {
        var sut = new Day2();
        Day2.Result result = sut.executeInstruction(currentPointer, inst);

        assertEquals(expected, result.steps());
    }

    @ParameterizedTest
    @CsvSource({"roygbv,11","vbgyor,30","vvvvvv,35"})
    public void travelAndCountSteps_false(String program, Integer expected) {
        var sut = new Day2();
        var result = sut.travelAndCountSteps(program, false);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({"rybryb,rrbbyy","vrvbvg,rvvvbg"})
    public void maximizeProgram(String program, String expected) {
        var sut = new Day2();
        var result = sut.maximizeProgram(program);

        assertEquals(expected, result);
    }

    @ParameterizedTest
    @CsvSource({"rybryb,32","vrvbvg,33","groovyyoyo,55"})
    public void travelAndCountSteps_true(String program, Integer expected) {
        var sut = new Day2();
        var result = sut.travelAndCountSteps(program, true);

        assertEquals(expected, result);
    }

    @Test
    public void partA_Actual() {
        var sut = new Day2();
        var result = sut.partA();

        assertEquals("3485", result);
    }

    @Test
    public void partB_Actual() {
        var sut = new Day2();
        var result = sut.partB();

        assertEquals("6013", result);
    }
}
