package model;
public class Application {
    private final String applicationId;
    private final String studentId;
    private final String opportunityId;
    private String status;

    public Application(String applicationId, String studentId, String opportunityId, String status) {
        this.applicationId = applicationId;
        this.studentId = studentId;
        this.opportunityId = opportunityId;
        this.status = "Pending";
    }

    public String getApplicationId() { return applicationId; }
    public String getStudentId() { return studentId; }
    public String getOpportunityId() { return opportunityId; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }
}