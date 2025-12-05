package com.aoc.aoc2025;

import com.aoc.aoc2025.day4.PrintingDepartment;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class PrintingDepartmentTests {

    @Test
    public void ReadFile_Should_ReturnCorrectArrayMatrix() {
        PrintingDepartment pd = new PrintingDepartment();
        var pathToFile = "src/test/java/resources/testInputDay4";
        var expected = new ArrayList<String[]>(){
            {
                add(new String[]{".", ".", "@", "@", ".", "@", "@", "@", "@", "."});
                add(new String[]{"@", "@", "@", ".", "@", ".", "@", ".", "@", "@"});
                add(new String[]{"@", "@", "@", "@", "@", ".", "@", ".", "@", "@"});
                add(new String[]{"@", ".", "@", "@", "@", "@", ".", ".", "@", "."});
                add(new String[]{"@", "@", ".", "@", "@", "@", "@", ".", "@", "@"});
                add(new String[]{".", "@", "@", "@", "@", "@", "@", "@", ".", "@"});
                add(new String[]{".", "@", ".", "@", ".", "@", ".", "@", "@", "@"});
                add(new String[]{"@", ".", "@", "@", "@", ".", "@", "@", "@", "@"});
                add(new String[]{".", "@", "@", "@", "@", "@", "@", "@", "@", "."});
                add(new String[]{"@", ".", "@", ".", "@", "@", "@", ".", "@", "."});
            }
        };

        var result = pd.readFile(pathToFile);

        for (int i = 0; i < expected.size(); i++) {
            Assertions.assertArrayEquals(expected.get(i), result.get(i), "Arrays at index " + i + " are not equal.");
        }
    }
}
