package ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import model.Person;
import ui.components.CustomButton;
import ui.components.Header;
import ui.components.NavTab;
import ui.components.StatusBadge;

public class StudentDashboard {
    private final Stage stage;
    private final Person student;
    private final Runnable onLogout;
    private VBox contentArea;

    public StudentDashboard(Stage stage, Person student, Runnable onLogout) {
        this.stage = stage;
        this.student = student;
        this.onLogout = onLogout;
    }

    public Scene createScene() {
        BorderPane root = new BorderPane();

        Header header = new Header(student, onLogout);
        
        String[] tabs = {"List of Opportunities", "My Applications Status", "Weekly Reports"};
        NavTab tabBar = new NavTab(tabs, selectedTab -> {
            switch (selectedTab) {
                case "List of Opportunities":
                    showOpportunitiesTab();
                    break;
                case "My Applications Status":
                    showApplicationsTab();
                    break;
                case "Weekly Reports":
                    showWeeklyReportsTab();
                    break;
            }
        });
        VBox topSection = new VBox(header, tabBar);
        root.setTop(topSection);

        contentArea = new VBox(12);
        contentArea.setPadding(new Insets(20));

        ScrollPane scrollPane = new ScrollPane(contentArea);
        scrollPane.setFitToWidth(true);
        root.setCenter(scrollPane);

        showOpportunitiesTab(); // Show the first tab by default
        return new Scene(root, 1024, 640);
    }

    private void showOpportunitiesTab() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new Label("List of Available Internship Opportunities."));
        // TODO: Implement the actual list of opportunities with details and apply buttons
    }

    private void showApplicationsTab() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new Label("My Application Status."));
        // TODO: Implement the actual list of applications with details and status
    }

    private void showWeeklyReportsTab() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new Label("Weekly Reports."));
        // TODO: Implement the actual list of weekly reports with details and submission options
    }
}
