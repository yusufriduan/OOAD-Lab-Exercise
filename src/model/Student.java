package model;
public class Student extends Person {
    // TODO: Once both AcademicSupervisor and CompanySupervisor classes are implemented, Yusuf needs to add a field for the supervisor ID or reference if needed.
    public Student(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getRole() {
        return "Student";
    }
}
