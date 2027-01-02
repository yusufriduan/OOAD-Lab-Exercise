import model.*;
import storage.CsvStorage;

import javafx.application.Application;
import javafx.stage.Stage;
import java.util.*;
import ui.RoleSelectionScreen;
import ui.StudentDashboard;
import ui.CoordinatorDashboard;

public class Main extends Application {
    private List<Person> loadUsers() {
        List<Person> users = new ArrayList<>();
        List<String[]> rows = CsvStorage.readRows("users.csv");

        for (String[] row : rows) {
            if (row.length < 4) continue; // Skip invalid rows
            String id = row[0].trim();
            String name = row[1].trim();
            String email = row[2].trim();
            String role = row[3].trim();
            // String extra = row.length > 4 ? row[4].trim() : ""; // For roles that have extra info, like company name for CompanySupervisor
            switch (role.toLowerCase()) {
                case "student":
                    users.add(new Student(id, name, email));
                    break;
                // case "academic_supervisor":
                //     users.add(new AcademicSupervisor(id, name, email, extra));
                //     break;
                // case "company_supervisor":
                //     users.add(new CompanySupervisor(id, name, email, extra));
                //     break;
                case "coordinator":
                    users.add(new Coordinator(id, name, email));
                    break;
            }
        }
        return users;
    }

    @Override
    public void start(Stage primaryStage) {
        List<Person> users = loadUsers();

        RoleSelectionScreen picker = new RoleSelectionScreen(primaryStage, users, selectedUser -> {
            System.out.println("Entering as: " + selectedUser.getName() + " (" + selectedUser.getRole() + ")");
            // Switch scene here based on selectedUser's role
            switch (selectedUser.getRole().toLowerCase()) {
                case "student":
                    StudentDashboard studentDashboard = new StudentDashboard(primaryStage, selectedUser, () -> {
                        // On logout, return to role selection screen
                        start(primaryStage);
                    });
                    primaryStage.setScene(studentDashboard.createScene());
                    break;
                // case "academic_supervisor":
                //     // Load Academic Supervisor Dashboard
                //     break;
                // case "company_supervisor":
                //     // Load Company Supervisor Dashboard
                //     break;
                case "coordinator":
                    CoordinatorDashboard coordinatorDashboard = new CoordinatorDashboard(primaryStage, selectedUser, () -> {
                        // On logout, return to role selection screen
                        start(primaryStage);
                    });
                    primaryStage.setScene(coordinatorDashboard.createScene());
                    break;
            }
        });

        picker.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}