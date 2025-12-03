package com.aoc.aoc2025.day3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Lobby {
    public static void main(String[] args) {
        Lobby lobby = new Lobby();
        ArrayList<String> input = lobby.readFile("src/main/resources/input/day3");

        if (input == null) {
            IO.println("No input found.");
            return;
        }

        // Print results
        IO.println("Largest Joltage Sum: " + lobby.findLargestJoltageSum(input));
    }

    private ArrayList<String> readFile(String pathToFile) {
        ArrayList<String> lines = new ArrayList<String>();
        File myObj = new File(pathToFile);

        // try-with-resources: Scanner will be closed automatically
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine().trim();
                if (!line.isEmpty()) {
                    lines.add(line);
                }
            }
            return lines;
        } catch (FileNotFoundException e) {
            IO.println("An error occurred.");
            e.printStackTrace();
            return null;
        }
    }

    protected int findLargestJoltageSum (ArrayList<String> input) {
        int sum = 0;
        ArrayList<Integer> maxJoltages = new ArrayList<Integer>();

        for (String line : input) {
            char[] chars = line.trim().toCharArray();
            int max1 = -1; // first digit
            int max2 = -1; // second digit

            for (int i = 0; i < chars.length; i++) {
                char c = chars[i];
                int value = Character.getNumericValue(c);

                if (i != chars.length - 1) {
                    if (value > max1) {
                        max1 = value;
                        max2 = -1;
                    } else if (value > max2) {
                        max2 = value;
                    }
                } else if (value > max2) {
                    max2 = value;
                }
            }

            String number = max1 + "" + max2;
            sum += Integer.parseInt(number);
        }

        return sum;
    }
}
