package ui;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.*;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import model.Person;
import model.Application;
import model.Opportunity;

import java.util.List;

import controller.ApplicationController;
import controller.OpportunityController;
import ui.components.CustomButton;
import ui.components.Header;
import ui.components.NavTab;
import ui.components.StatusBadge;
import ui.components.ConfirmDialog;

public class CoordinatorDashboard {
    private final Person coordinator;
    private final Runnable onLogout;
    private final ApplicationController applicationController = new ApplicationController();
    private VBox contentArea;

    public CoordinatorDashboard(Stage stage, Person coordinator, Runnable onLogout) {
        this.coordinator = coordinator;
        this.onLogout = onLogout;
    }

    public Scene createScene() {
        BorderPane root = new BorderPane();

        Header header = new Header(coordinator, onLogout);
        
        String[] tabs = {"Internship Request", "Internship Listing", "Internship Summarize"};
        NavTab tabBar = new NavTab(tabs, selectedTab -> {
            switch (selectedTab) {
                case "Internship Request":
                    showInternshipRequestTab();
                    break;
                case "Internship Listing":
                    showInternshipListingTab();
                    break;
                case "Internship Summarize":
                    showInternshipSummarizeTab();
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

        showInternshipRequestTab(); // Show the first tab by default
        return new Scene(root, 1024, 640);
    }

    private void showInternshipRequestTab() {
        contentArea.getChildren().clear();

        // Rounded table container
        GridPane table = new GridPane();
        table.setHgap(20);
        table.setVgap(15);
        table.setPadding(new Insets(16, 24, 16, 24));
        table.setStyle(
            "-fx-background-color: #8c8f91;" +
            "-fx-background-radius: 10;"
        );

        // Column widths & alignment
        double[] widths = {8, 20, 25, 25, 14, 8};
        for (double w : widths) {
            ColumnConstraints col = new ColumnConstraints();
            col.setPercentWidth(w);
            col.setHalignment(HPos.CENTER);
            table.getColumnConstraints().add(col);
        }

        // 1. Header row (row 0)
        String[] headers = {"No.", "Name", "Position", "Company", "Status", ""};
        for (int col = 0; col < headers.length; col++) {
            Label headerLabel = new Label(headers[col]);
            headerLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px;");
            table.add(headerLabel, col, 0);
        }

        // 2. Data rows from application.csv via ApplicationController
        List<Application> apps = applicationController.getAllApplications();

        for (int i = 0; i < apps.size(); i++) {
            int rowIndex = i + 1;
            Application app = apps.get(i);

            String studentName = (app.getStudent() != null) ? app.getStudent().getName() : "N/A";
            String position = (app.getOpportunity() != null) ? app.getOpportunity().getPosition() : "N/A";
            String company = (app.getOpportunity() != null) ? app.getOpportunity().getCompany() : "N/A";
            String status = app.getStatus();

            Label noLabel = new Label(String.valueOf(i + 1));
            Label nameLabel = new Label(studentName);
            Label posLabel = new Label(position);
            Label companyLabel = new Label(company);
            Label statusLabel = new Label(status);

            for (Label lbl : new Label[]{noLabel, nameLabel, posLabel, companyLabel, statusLabel}) {
                lbl.setStyle("-fx-text-fill: white; -fx-font-size: 13px;");
            }

            table.add(noLabel, 0, rowIndex);
            table.add(nameLabel, 1, rowIndex);
            table.add(posLabel, 2, rowIndex);
            table.add(companyLabel, 3, rowIndex);
            table.add(statusLabel, 4, rowIndex);

            // White rounded ">" button in column 5
            Button arrowBtn = new Button(">");
            arrowBtn.setPrefWidth(44);
            arrowBtn.setStyle(
                "-fx-background-color: white;" +
                "-fx-text-fill: #333333;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
            );

            arrowBtn.setOnAction(e -> {
                System.out.println("Clicked application ID: " + app.getApplicationId());
                // Open detail view or ConfirmDialog here
            });

            table.add(arrowBtn, 5, rowIndex);
        }

        contentArea.getChildren().add(table);
    }

    private void showInternshipListingTab() {

    }

    private void showInternshipSummarizeTab() {

    }
}
