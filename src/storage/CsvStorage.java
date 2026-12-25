package storage;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class CsvStorage {
    private static Path resolvePath(String filename) {
        // 1. Running from IDE: Use project root as base
        Path rootPath = Paths.get("data", filename);
        if (Files.exists(rootPath)) {
            return rootPath;
        }

        // 2. Running from inside src directory: Use src
        Path parentPath = Paths.get("..", "data", filename);
        if (Files.exists(parentPath)) {
            return parentPath;
        }

        try {
            Files.createDirectories(rootPath.getParent());
            Files.createFile(rootPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return rootPath;
    }

    // Read CSV file and return list of rows, each row is an array of strings
    public static List<String[]> readRows(String filename) {
        List<String[]> rows = new ArrayList<>();
        Path path = resolvePath(filename);

        if (Files.exists(path)) {
            try (BufferedReader br = Files.newBufferedReader(path)) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] values = line.split("\\s*,\\s*");
                    rows.add(values);
                }
            } catch (IOException e) {
                System.err.println("Error reading CSV " + filename + ": " + e.getMessage());
            }
        }
        return rows;
    }

    // Overwrite CSV file with given header and rows
    public static void writeRows(String filename, String header, List<String[]> rows) {
        Path path = resolvePath(filename);

        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            try (BufferedWriter bw = Files.newBufferedWriter(path)) {
                bw.write(header);
                bw.newLine();
                for (String[] row : rows) {
                    bw.write(String.join(", ", row));
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Error writing CSV " + filename + ": " + e.getMessage());
        }
    }
}