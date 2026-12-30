package controller;

import model.Student;

import storage.CsvStorage;
import java.util.*;

public class UserController {
    private static final String FILE = "users.csv";

    public Student getStudentById(String id) {
        List<String[]> rows = CsvStorage.readRows(FILE);
        for (String[] row : rows) {
            if (row.length >= 4) {
                String name = row[1].trim();
                String email = row[2].trim();
                String role = row[3].trim();
                if ("Student".equalsIgnoreCase(role)) 
                    return new Student(id, name, email);             
            }
        }
        return null;
    }
}
