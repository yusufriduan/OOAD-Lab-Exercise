package model;
public class Student extends Person {
    public Student(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getRole() {
        return "Student";
    }
}
