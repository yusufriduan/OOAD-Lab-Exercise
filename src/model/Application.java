package model;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class Application {
    private final String applicationId;
    private Student student;
    private Opportunity opportunity;
    private String status;
    private LocalDate appliedDate;
    private String resumeFileName;
    private String resumeFileSize;

    public Application(String applicationId, Student student, Opportunity opportunity, String status, LocalDate appliedDate, String resumeFileName, String resumeFileSize) {
        this.applicationId = applicationId;
        this.student = student;
        this.opportunity = opportunity; // This will be set later when the opportunity is fetched from the OpportunityController;
        this.status = status;
        this.appliedDate = appliedDate;
        this.resumeFileName = resumeFileName;
        this.resumeFileSize = resumeFileSize;
    }

    public String getApplicationId() { return applicationId; }
    public Student getStudent() { return student; }
    public Opportunity getOpportunity() { return opportunity; }
    public String getStatus() { return status; }
    public LocalDate getAppliedDate() { return appliedDate; }
    public String getFormattedAppliedDate() { return appliedDate.format(DateTimeFormatter.ofPattern("d/M/yyyy")); }
    public String getResumeFileName() { return resumeFileName; }
    public String getResumeFileSize() { return resumeFileSize; }

    public void setStatus(String status) {
        this.status = status;
    }
}