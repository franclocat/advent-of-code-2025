package com.aoc.aoc2025.day4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class PrintingDepartment {
    public ArrayList<String[]> readFile(String pathToFile) {
        ArrayList<String[]> outerList = new ArrayList<>();
        File myObj = new File(pathToFile);

        // try-with-resources: Scanner will be closed automatically
        try (Scanner myReader = new Scanner(myObj)) {
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] innerList = line.split("");
                    outerList.add(innerList);
                }
            }
            return outerList;
        } catch (FileNotFoundException e) {
            IO.println("An error occurred.");
            e.printStackTrace();
            return null;
        }
    }


}
