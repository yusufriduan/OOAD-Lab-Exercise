import javafx.application.Application;
import javafx.stage.Stage;
import model.*;
import ui.RoleSelectionScreen;

import java.util.List;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Sample implementation of user selection screen with dummy users (will be replaced with actual user data)
        List<Person> sampleUsers = List.of(
            new Student("1211101234", "Aina Rahman", "aina@student.mmu.edu.my")
            // Add AcademicSupervisor, CompanySupervisor, Coordinator here
        );

        RoleSelectionScreen picker = new RoleSelectionScreen(primaryStage, sampleUsers, selectedUser -> {
            System.out.println("Entering as: " + selectedUser.getName() + " (" + selectedUser.getRole() + ")");
            // Switch scene here based on selectedUser's role
        });

        picker.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}