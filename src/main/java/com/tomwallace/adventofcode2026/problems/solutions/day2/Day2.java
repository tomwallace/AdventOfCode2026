package com.tomwallace.adventofcode2026.problems.solutions.day2;

import com.tomwallace.adventofcode2026.problems.Difficulty;
import com.tomwallace.adventofcode2026.problems.IAdventProblemSet;
import com.tomwallace.adventofcode2026.utilities.FileUtility;

import java.util.*;

public class Day2 implements IAdventProblemSet {

    /***
     * {@inheritDoc}
     */
    public String description() {
        return "Fulminating Farmland";
    }

    /***
     * {@inheritDoc}
     */
    public Integer sortOrder() {
        return 2;
    }

    /***
     * {@inheritDoc}
     */
    public String partA() {
        var filePath = FileUtility.dataPath + "Day2Input.txt";
        var lines = FileUtility.parseFileToList(filePath, line -> line);
        var total = travelAndCountSteps(lines.getFirst(), false);
        return total.toString();
    }

    /***
     * {@inheritDoc}
     */
    public String partB() {
        var filePath = FileUtility.dataPath + "Day2Input.txt";
        var lines = FileUtility.parseFileToList(filePath, line -> line);
        var total = travelAndCountSteps(lines.getFirst(), true);
        return total.toString();
    }

    /***
     * {@inheritDoc}
     */
    public Difficulty difficulty() {
        return Difficulty.EASY;
    }

    /***
     * {@inheritDoc}
     */
    public Boolean isFavorite() {
        return false;
    }

    public final char[] ColorArray = "roygbv".toCharArray();

    protected Integer travelAndCountSteps(String program, boolean optimizeProgram) {
        var pointer = 0;
        var steps = 0;

        if (optimizeProgram)
            program = maximizeProgram(program);

        for(char inst : program.toCharArray()) {
            var result = executeInstruction(pointer, inst);
            pointer = result.newPointer;
            steps += result.steps;
        }

        return steps;
    }

    protected Result executeInstruction(Integer currentPointer, char inst) {
        var newPointer = currentPointer;
        var steps = 0;
        do {
            newPointer++;
            steps++;
            if (newPointer >= ColorArray.length) {
                newPointer = 0;
            }
            if (ColorArray[newPointer] == inst) {
                return new Result(newPointer, steps);
            }
        } while (true);
        // Can never get here
    }

    protected String maximizeProgram(String originalProgram) {
        // Get map with count of same chars in each string
        var instCountMap = new HashMap<String, Integer>();
        for(char inst : originalProgram.toCharArray()) {
            if (!instCountMap.containsKey(String.valueOf(inst))) {
                instCountMap.put(String.valueOf(inst), 1);
            } else {
                var current = instCountMap.get(String.valueOf(inst));
                //noinspection Java8MapApi
                instCountMap.put(String.valueOf(inst), current + 1);
            }
        }
        // Set initial states assuming r which will give most steps
        var currentInst = "r";
        var newProgram = new StringBuilder(repeatedLetters(currentInst, instCountMap.get(currentInst)));
        var usedInsts = new ArrayList<String>();
        usedInsts.add(currentInst);
        // Loop over until we have used all the letters
        while (usedInsts.size() < instCountMap.size()) {
            var mostSteps = 0;
            var targetInst = "";
            var potentialInsts = instCountMap.keySet().stream()
                    .filter(k -> !usedInsts.contains(k) && !k.equals(currentInst))
                    .toList();
            for(String potentialInst : potentialInsts) {
                var steps = countStepsBetweenInst(currentInst, potentialInst);
                if (steps > mostSteps) {
                    mostSteps = steps;
                    targetInst = potentialInst;
                }
            }

            usedInsts.add(targetInst);
            newProgram.append(repeatedLetters(targetInst, instCountMap.get(targetInst)));
        }

        return newProgram.toString();
    }

    private Integer countStepsBetweenInst(String inst1, String inst2) {
        var newPointer = List.of(ColorArray).indexOf(inst1);
        var steps = 0;
        do {
            newPointer++;
            steps++;
            if (newPointer >= ColorArray.length) {
                newPointer = 0;
            }
            if (ColorArray[newPointer] == inst2.charAt(0)) {
                return steps;
            }
        } while (true);
        // Can never get here
    }

    private String repeatedLetters(String letter, Integer num) {
        return String.valueOf(letter).repeat(Math.max(0, num));
    }

    protected record Result(Integer newPointer, Integer steps) {
    }
}
