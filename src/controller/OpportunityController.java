package controller;

import model.Opportunity;
import storage.CsvStorage;

import java.util.*;

public class OpportunityController {
    // View all opportunities (useful for StudentDashboard and CoordinatorDashboard)
    public List<Opportunity> viewOpportunities() {
        List<Opportunity> list = new ArrayList<>();
        List<String[]> rows = CsvStorage.readRows("opportunity.csv");

        for (String[] row : rows) {
            if (row.length >= 9) {
                String id = row[0].trim();
                String company = row[1].trim();
                String position = row[2].trim();
                String location = row[3].trim();
                String workMode = row[4].trim();
                int capacity = Integer.parseInt(row[5].trim());
                int filled = Integer.parseInt(row[6].trim());
                String status = row[7].trim();
                String description = row[8].trim();

                Opportunity opportunity = new Opportunity(id, company, position, location, workMode, capacity, filled, status, description);
                list.add(opportunity);
            }
        }
        return list;
    }

    // Get a specific opportunity by ID (useful for ApplicationController)
    public Opportunity getOpportunityById(String opportunityId) {
        for (Opportunity opp : viewOpportunities()) {
            if (opp.getId().equalsIgnoreCase(opportunityId)) {
                return opp;
            }
        }
        return null;
    }
}
