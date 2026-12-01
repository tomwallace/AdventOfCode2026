package com.tomwallace.adventofcode2026.problems.solutions.day1;

import com.tomwallace.adventofcode2026.utilities.FileUtility;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day1Tests {

    @Test
    public void multiplyMostCommonIds_true() {
        var filePath = FileUtility.testDataPath + "Day1TestInputA.txt";
        var sut = new Day1();
        var result = sut.multiplyMostCommonIds(filePath, true);

        assertEquals(186276, result);
    }

    @Test
    public void multiplyMostCommonIds_false() {
        var filePath = FileUtility.testDataPath + "Day1TestInputA.txt";
        var sut = new Day1();
        var result = sut.multiplyMostCommonIds(filePath, false);

        assertEquals(193050, result);
    }

    @Test
    public void partA_Actual() {
        var sut = new Day1();
        var result = sut.partA();

        assertEquals("485695285", result);
    }

    @Test
    public void partB_Actual() {
        var sut = new Day1();
        var result = sut.partB();

        assertEquals("104035328", result);
    }
}
