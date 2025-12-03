package com.aoc.aoc2025.day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SecretEntrance {
    public static void main(String[] args) {
        SecretEntrance se = new SecretEntrance();
        ArrayList<String> input = se.readFile("src/main/resources/input/day1.txt");
        IO.println("Times on zero:" + se.findTimesOnZero(input));
        IO.println("Times over zero:" + se.findTimesOverZero(input));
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

    private int findTimesOnZero(List<String> input) {
        int currentPosition = 50;
        int timesPointedZero = 0;

        for (String line: input) {
            String direction = line.trim().substring(0,1);
            int steps = Integer.parseInt(line.trim().substring(1));

            if (direction.equals("L")) {
                int toSubtract = currentPosition - steps;

                if (toSubtract <= 0) {
                    currentPosition = 100 + toSubtract;
                } else {
                    currentPosition = currentPosition - steps;
                }
            } else if (direction.equals("R")) {
                int toAdd = currentPosition + steps;
                if (toAdd >= 100) {
                    currentPosition = toAdd % 100;
                } else {
                    currentPosition = toAdd;
                }
            }
            currentPosition = currentPosition % 100;

            if (currentPosition == 0) {
                timesPointedZero += 1;
            }
        }
        return timesPointedZero;
    }

    private int findTimesOverZero(List<String> input) {
        int currentPosition = 50;
        int timesPointedZero = 0;

        for (String line: input) {
            String direction = line.trim().substring(0,1);
            int steps = Integer.parseInt(line.trim().substring(1));

            if (direction.equals("L")) {
                // For left moves find the first step t0 (1..100) where (currentPosition - t0) % 100 == 0.
                // If currentPosition == 0 the first hit is at t0 = 100. Otherwise t0 = currentPosition.
                int t0 = (currentPosition == 0) ? 100 : currentPosition;
                if (steps >= t0) {
                    timesPointedZero += 1 + (steps - t0) / 100;
                }

                // update position after moving left 'steps' on a 0..99 circle
                int toSubtract = (currentPosition - steps) % 100;
                if (toSubtract < 0) toSubtract += 100;
                currentPosition = toSubtract;

            } else if (direction.equals("R")) {
                // For right moves first step t0 (1..100) where (currentPosition + t0) % 100 == 0.
                // t0 = (100 - currentPosition) % 100, but if that yields 0 the first hit is at t0 = 100.
                int t0 = (100 - currentPosition) % 100;
                if (t0 == 0) t0 = 100;
                if (steps >= t0) {
                    timesPointedZero += 1 + (steps - t0) / 100;
                }

                // update position after moving right 'steps'
                currentPosition = (currentPosition + steps) % 100;
            }
            // ensure 0..99
            currentPosition = currentPosition % 100;
        }
        return timesPointedZero;
    }
}
