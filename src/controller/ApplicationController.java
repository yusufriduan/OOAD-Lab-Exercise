package controller;

import model.Application;
import model.Opportunity;
import storage.CsvStorage;

import java.util.*;
import java.time.*;

public class ApplicationController {
    private static final String FILE = "application.csv";
    private static final String HEADER = "id, studentId, opportunityId, status, appliedDate";
    private final OpportunityController opportunityController = new OpportunityController();

    // Return ALL applications from the CSV file (useful for Coordinator)
    public List<Application> getAllApplications() {
        List<Application> list = new ArrayList<>();
        List<String[]> rows = CsvStorage.readRows(FILE);

        for (String[] row : rows) {
            if (row.length >= 5) {
                String applicationId = row[0].trim();
                String studentId = row[1].trim();
                Opportunity opportunity = opportunityController.getOpportunityById(row[2].trim()); // Fetch the Opportunity object
                String status = row[3].trim();
                LocalDate appliedDate = LocalDate.parse(row[4].trim());
                String resumeFileName = row[5].trim();
                String resumeFileSize = row[6].trim();

                Application app = new Application(applicationId, studentId, opportunity, status, appliedDate, resumeFileName, resumeFileSize);
                list.add(app);
            }
        }
        return list;
    }

    // Return applications for a specific student (useful for StudentDashboard)
    public List<Application> getApplicationsByStudent(String studentId) {
        List<Application> list = new ArrayList<>();
        for (Application app : getAllApplications()) {
            if (app.getStudentId().equalsIgnoreCase(studentId))
                list.add(app);
        }
        return list;
    }

    // Apply for an opportunity (useful for StudentDashboard)
    public void apply(String studentId, String opportunityId) {
        List<String[]> rows = CsvStorage.readRows(FILE);
        String newApplicationId = String.format("APP-%02d", rows.size() + 1);
        rows.add(new String[]{newApplicationId, studentId, opportunityId, "Pending", LocalDate.now().toString()});
        // TODO: Implement resume file handling (file name and size) when applying
        CsvStorage.writeRows(FILE, HEADER, rows);
    }

    // Withdraw an application (useful for StudentDashboard)
    public boolean withdraw(String applicationId) {
        List<String[]> rows = CsvStorage.readRows(FILE);
        boolean removed = rows.removeIf(row -> row.length >= 4 && row[0].trim().equalsIgnoreCase(applicationId.trim()) && "Pending".equalsIgnoreCase(row[3].trim()));
        if (removed)
            CsvStorage.writeRows(FILE, HEADER, rows);
        return removed;
    }
}
