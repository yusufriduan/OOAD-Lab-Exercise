package model;

public class Coordinator extends Person {
    public Coordinator(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getRole() {
        return "Coordinator";
    }
}
