package model;

public class Opportunity {
    private String id;
    private String company;
    private String position;
    private String location;
    private String workMode;
    private int capacity;
    private int filled;
    private String status;
    private String description;

    public Opportunity(String id, String company, String position, String location, String workMode, int capacity, int filled, String status, String description) {
        this.id = id;
        this.company = company;
        this.position = position;
        this.location = location;
        this.workMode = workMode;
        this.capacity = capacity;
        this.filled = filled;
        this.status = status;
        this.description = description;
    }

    public String getId() {
        return id;
    }

    public String getCompany() {
        return company;
    }

    public String getPosition() {
        return position;
    }

    public String getLocation() {
        return location;
    }

    public String getWorkMode() {
        return workMode;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getFilled() {
        return filled;
    }

    public String getStatus() {
        return status;
    }

    public String getDescription() {
        return description;
    }
}
