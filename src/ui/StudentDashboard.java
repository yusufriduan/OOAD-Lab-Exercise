package ui;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.*;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;

import model.Person;
import model.Application;
import model.Opportunity;
import controller.ApplicationController;
import controller.OpportunityController;
import ui.components.CustomButton;
import ui.components.Header;
import ui.components.NavTab;
import ui.components.StatusBadge;
import ui.components.ConfirmDialog;

public class StudentDashboard {
    private final Person student;
    private final Runnable onLogout;
    private VBox contentArea;

    public StudentDashboard(Stage stage, Person student, Runnable onLogout) {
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
        OpportunityController oppController = new OpportunityController();
        ApplicationController appController = new ApplicationController();

        java.util.Set<String> appliedOpportunityIds = new java.util.HashSet<>();
        for (Application app : appController.getApplicationsByStudent(student.getId()))
            if (app.getOpportunity() != null)
                appliedOpportunityIds.add(app.getOpportunity().getId());

        List<Opportunity> availableOpportunities = oppController.viewOpportunities().stream()
            .filter(opp -> !appliedOpportunityIds.contains(opp.getId()) && opp.getFilled() < opp.getCapacity() && "Open".equalsIgnoreCase(opp.getStatus()))
            .toList();

        TableView<Opportunity> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setItems(FXCollections.observableArrayList(availableOpportunities));

        TableColumn<Opportunity, String> idCol = new TableColumn<>("Company");
        idCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCompany()));
        idCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Opportunity, String> posCol = new TableColumn<>("Position");
        posCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPosition()));
        posCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Opportunity, String> locCol = new TableColumn<>("Location and Work Mode");
        locCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getLocation() + " (" + data.getValue().getWorkMode() + ")"));
        locCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Opportunity, String> numAppCol = new TableColumn<>("Capacity");
        numAppCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFilled() + "/" + data.getValue().getCapacity()));
        numAppCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Opportunity, Void> actionCol = new TableColumn<>("Action");
        actionCol.setCellFactory(col -> new TableCell<>(){
            private final CustomButton viewBtn = new CustomButton("View Details", CustomButton.Variant.DEFAULT);

            {
                setAlignment(Pos.CENTER);
                viewBtn.setOnAction(e -> {
                    Opportunity app = getTableView().getItems().get(getIndex());
                    showOpportunityDetails(app);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(viewBtn);
                }
            }
        });

        table.getColumns().addAll(List.of(idCol, posCol, locCol, numAppCol, actionCol));
        contentArea.getChildren().addAll(new Label("List of Available Internship Opportunities."), table);
    }

    private void showApplicationsTab() {
        contentArea.getChildren().clear();
        ApplicationController appController = new ApplicationController();
        List<Application> myApplications = appController.getApplicationsByStudent(student.getId());
        TableView<Application> table = createApplicationsTable(myApplications);
        contentArea.getChildren().addAll(new Label("My Application Status."), table);
    }

    private void showWeeklyReportsTab() {
        contentArea.getChildren().clear();
        contentArea.getChildren().add(new Label("Weekly Reports."));
        // TODO: Implement the actual list of weekly reports with details and submission options
    }

    private TableView<Application> createApplicationsTable(List<Application> applications) {
        TableView<Application> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setItems(FXCollections.observableArrayList(applications));

        TableColumn<Application, String> idCol = new TableColumn<>("Application ID");
        idCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getApplicationId()));
        idCol.setStyle("-fx-alignment: CENTER;");
        
        TableColumn<Application, String> oppIdCol = new TableColumn<>("Company");
        oppIdCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getOpportunity().getCompany()));
        oppIdCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Application, String> posCol = new TableColumn<>("Position");
        posCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getOpportunity().getPosition()));
        posCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Application, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStatus()));
        statusCol.setCellFactory(col -> new TableCell<>() {
            {
                setAlignment(Pos.CENTER);
            }
            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setGraphic(null);
                } else {
                    StatusBadge badge = new StatusBadge(status);
                    setGraphic(badge);
                }
            }
        });

        TableColumn<Application, Void> actionCol = new TableColumn<>("Action");
        actionCol.setCellFactory(col -> new TableCell<>(){
            private final CustomButton viewBtn = new CustomButton("View Details", CustomButton.Variant.DEFAULT);

            {
                setAlignment(Pos.CENTER);
                viewBtn.setOnAction(e -> {
                    Application app = getTableView().getItems().get(getIndex());
                    showApplicationsDetails(app);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(viewBtn);
                }
            }
        });
        table.getColumns().addAll(List.of(idCol, oppIdCol, posCol, statusCol, actionCol));
        return table;
    }

    private void showDetailsWindow(Opportunity opportunity, Application application) {
        boolean isApplied = application != null;

        Stage detailsStage = new Stage();
        detailsStage.setTitle(isApplied ? "Application Details - " + application.getApplicationId() : "Opportunity Details - " + opportunity.getId());

        VBox rightBox = new VBox(4);
        rightBox.setAlignment(Pos.CENTER);
        
        if(isApplied) {
        StatusBadge badge = new StatusBadge(application.getStatus());
        Label dateLabel = new Label("Applied on: " + application.getFormattedAppliedDate());
        dateLabel.setStyle("-fx-text-fill:white; -fx-font-size: 14px;");
        rightBox.getChildren().addAll(badge, dateLabel);
        } else {
            CustomButton applyBtn = new CustomButton("Apply", CustomButton.Variant.PRIMARY);
            applyBtn.setOnAction(e -> {
                // TODO: Implement resume file upload and validation before applying
                ConfirmDialog.showConfirm("Apply for Opportunity", "Are you sure you want to apply for this opportunity?",
                    () -> {
                        new ApplicationController().apply(student.getId(), opportunity.getId());
                        detailsStage.close();
                        showApplicationsTab();
                    }
                );
            });
            rightBox.getChildren().add(applyBtn);
        }
        Header detailsHeader = new Header(opportunity.getPosition(), opportunity.getCompany(), rightBox);

        // Details section with scrollable content
        VBox detailsContent = new VBox(12);
        detailsContent.setPadding(new Insets(16));
        detailsContent.setStyle("-fx-background-color: #738BAF; -fx-background-radius: 8;");
        Label descriptionLabel = new Label("About the Job:");
        Label descriptionContentLabel = new Label(opportunity.getDescription());
        descriptionContentLabel.setWrapText(true);
        descriptionLabel.setWrapText(true);
        Label locationAndWorkModeLabel = new Label("Location: " + opportunity.getLocation() + "\nWork Mode: " + opportunity.getWorkMode());
        locationAndWorkModeLabel.setWrapText(true);
        descriptionLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
        descriptionContentLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        locationAndWorkModeLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        detailsContent.getChildren().addAll(descriptionLabel, descriptionContentLabel, locationAndWorkModeLabel);

        VBox cardContainers = new VBox(12, detailsContent);

        if (isApplied) {
            VBox resumeCard = new VBox(10);
            resumeCard.setPadding(new Insets(16));
            resumeCard.setStyle("-fx-background-color: #A8BAC5; -fx-background-radius: 8;");

            HBox headerRow = new HBox(12);
            headerRow.setAlignment(Pos.CENTER_LEFT);

            Label sectionTitle = new Label("My Application");
            sectionTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white;");

            Region headerSpacer = new Region();
            HBox.setHgrow(headerSpacer, Priority.ALWAYS);

            headerRow.getChildren().addAll(sectionTitle, headerSpacer);
            
            if("Pending".equalsIgnoreCase(application.getStatus())) {
                CustomButton withdrawBtn = new CustomButton("Withdraw Application", CustomButton.Variant.DANGER);
                withdrawBtn.setOnAction(e -> {
                    ConfirmDialog.showConfirm("Withdraw Application", "Are you sure you want to withdraw this application?",
                        () -> {
                            new ApplicationController().withdraw(application.getApplicationId());
                            // TODO: Implement resume file deletion when withdrawing an application
                            detailsStage.close();
                            showApplicationsTab();
                        }
                    );
                });
                headerRow.getChildren().add(withdrawBtn);
            }

            HBox fileRow = new HBox(12);
            fileRow.setAlignment(Pos.CENTER_LEFT);

            String fileName = (application.getResumeFileName() != null && !application.getResumeFileName().isBlank())
                ? application.getResumeFileName()
                : "Resume attachment (Coming soon)";
            String fileSize = (application.getResumeFileSize() != null && !application.getResumeFileSize().isBlank())
                ? application.getResumeFileSize()
                : "—";

            Label fileNameLabel = new Label("📄 " + fileName);
            fileNameLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");

            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Label fileSizeLabel = new Label(fileSize);
            fileSizeLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");

            fileRow.getChildren().addAll(fileNameLabel, spacer, fileSizeLabel);
            resumeCard.getChildren().addAll(headerRow, fileRow);

            cardContainers.getChildren().add(resumeCard);
        }

        ScrollPane scrollPane = new ScrollPane(cardContainers);
        scrollPane.setFitToWidth(true);

        BorderPane detailsRoot = new BorderPane();
        detailsRoot.setPadding(new Insets(20));
        detailsRoot.setTop(detailsHeader);
        detailsRoot.setCenter(scrollPane);
        BorderPane.setMargin(scrollPane, new Insets(12, 0, 0, 0));

        Scene scene = new Scene(detailsRoot, 800, 600);
        detailsStage.setScene(scene);
        detailsStage.show();
    }

    private void showOpportunityDetails(Opportunity opportunity) {
        showDetailsWindow(opportunity, null);
    }

    private void showApplicationsDetails(Application application) {
        showDetailsWindow(application.getOpportunity(), application);
    }
}
