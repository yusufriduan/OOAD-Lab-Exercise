package model;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class Application {
    private final String applicationId;
    private final String studentId;
    private Opportunity opportunity;
    private String status;
    private LocalDate appliedDate;
    private String resumeFileName;
    private String resumeFileSize;

    public Application(String applicationId, String studentId, Opportunity opportunity, String status, LocalDate appliedDate, String resumeFileName, String resumeFileSize) {
        this.applicationId = applicationId;
        this.studentId = studentId;
        this.opportunity = opportunity; // This will be set later when the opportunity is fetched from the OpportunityController;
        this.status = status;
        this.appliedDate = appliedDate;
        this.resumeFileName = resumeFileName;
        this.resumeFileSize = resumeFileSize;
    }

    public String getApplicationId() { return applicationId; }
    public String getStudentId() { return studentId; }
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