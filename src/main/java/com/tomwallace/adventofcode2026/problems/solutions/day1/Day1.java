package com.tomwallace.adventofcode2026.problems.solutions.day1;

import com.tomwallace.adventofcode2026.problems.Difficulty;
import com.tomwallace.adventofcode2026.problems.IAdventProblemSet;
import com.tomwallace.adventofcode2026.utilities.FileUtility;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Day1 implements IAdventProblemSet {

    /***
     * {@inheritDoc}
     */
    public String description() {
        return "Dusty Shed";
    }

    /***
     * {@inheritDoc}
     */
    public Integer sortOrder() {
        return 1;
    }

    /***
     * {@inheritDoc}
     */
    public String partA() {
        var filePath = FileUtility.dataPath + "Day1Input.txt";
        var total = multiplyMostCommonIds(filePath, true);
        return total.toString();
    }

    /***
     * {@inheritDoc}
     */
    public String partB() {
        var filePath = FileUtility.dataPath + "Day1Input.txt";
        var total = multiplyMostCommonIds(filePath, false);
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

    protected Integer multiplyMostCommonIds(String filePath, Boolean sortDesc) {
        var ids = FileUtility.parseFileToList(filePath, Integer::parseInt);
        var idMap = new HashMap<Integer, Integer>();
        for(Integer id : ids) {
            if (idMap.containsKey(id)) {
                //noinspection DataFlowIssue
                idMap.compute(id, (k, current) -> current + 1);
            } else {
                idMap.put(id, 1);
            }
        }

        var orderedKeys = idMap.entrySet().stream()
                .sorted(sortDesc ? Map.Entry.comparingByValue(Comparator.reverseOrder()) : Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .toList();

        return orderedKeys.stream()
                .limit(3)
                .reduce(1, (a, b) -> a * b);
    }
}
