package ui;

import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.shape.*;
import javafx.stage.*;
import model.*;

import java.io.File;
import java.util.*;
import java.util.function.Consumer;

public class RoleSelectionScreen {

    private final Stage stage;
    private final List<Person> allUsers;
    private final Consumer<Person> onUserSelected;

    // Tracks which role is currently expanded (null = all collapsed)
    private String selectedRoleKey = null;
    private VBox roleListContainer;

    private final String[] roles = {
        "Student",
        "Academic Supervisor",
        "Company Supervisor",
        "Coordinator"
    };

    private final String[] displayLabels = {
        "Student",
        "Academic Supervisor",
        "Company Supervisor",
        "Industrial Training Coordinator"
    };

    public RoleSelectionScreen(Stage stage, List<Person> allUsers, Consumer<Person> onUserSelected) {
        this.stage = stage;
        this.allUsers = allUsers;
        this.onUserSelected = onUserSelected;
    }

    public Scene createScene() {
        HBox root = new HBox();
        root.setStyle(
            "-fx-background-color: radial-gradient(" +
            "focus-angle 0deg, focus-distance 0%, center 90% 10%, radius 75%, " +
            "#3a84ec, #004e9e 45%, #003e80 100%);"
        );

        // 1. Left Branding Panel (60%)
        VBox leftPane = createLeftBrandingPanel();
        HBox.setHgrow(leftPane, Priority.ALWAYS);

        // 2. Right Account Picker Panel (40%)
        VBox rightPane = createRightPickerPanel();
        rightPane.setPrefWidth(420);
        rightPane.setMinWidth(380);

        root.getChildren().addAll(leftPane, rightPane);
        return new Scene(root, 1024, 640);
    }

    private VBox createLeftBrandingPanel() {
        VBox left = new VBox(14);
        left.setAlignment(Pos.CENTER_LEFT);
        left.setPadding(new Insets(0, 40, 0, 48));

        File logoFile = new File("resources/mmu-logo.png");
        if (!logoFile.exists()) {
            logoFile = new File("../resources/mmu-logo.png");
        }

        if (logoFile.exists()) {
            ImageView logo = new ImageView(new Image(logoFile.toURI().toString()));
            logo.setFitWidth(220);
            logo.setPreserveRatio(true);
            left.getChildren().add(logo);
        } else {
            Label fallback = new Label("MMU");
            fallback.setStyle("-fx-text-fill: white; -fx-font-size: 46px; -fx-font-weight: bold;");
            left.getChildren().add(fallback);
        }

        Label line1 = new Label("Industrial Training");
        line1.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-family: 'Georgia', 'Serif';" +
            "-fx-font-size: 36px;"
        );

        Label line2 = new Label("Management System");
        line2.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-family: 'Georgia', 'Serif';" +
            "-fx-font-size: 36px;"
        );
        VBox.setMargin(line2, new Insets(0, 0, 0, 56));

        left.getChildren().addAll(line1, line2);
        return left;
    }

    private VBox createRightPickerPanel() {
        VBox right = new VBox(14);
        right.setAlignment(Pos.CENTER_LEFT);
        right.setPadding(new Insets(40, 36, 40, 36));
        right.setStyle(
            "-fx-background-color: #d3d3d1;" +
            "-fx-background-radius: 14 0 0 14;"
        );

        Label heading = new Label("Choose an account to continue");
        heading.setStyle(
            "-fx-text-fill: #111111;" +
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;"
        );
        VBox.setMargin(heading, new Insets(0, 0, 6, 0));

        roleListContainer = new VBox(12);
        rebuildRoleList();

        right.getChildren().addAll(heading, roleListContainer);
        return right;
    }

    private void rebuildRoleList() {
        roleListContainer.getChildren().clear();

        for (int i = 0; i < roles.length; i++) {
            String roleKey = roles[i];
            String displayText = displayLabels[i];
            boolean isSelected = roleKey.equals(selectedRoleKey);

            roleListContainer.getChildren().add(createRoleCard(displayText, roleKey, isSelected));

            if (isSelected) {
                roleListContainer.getChildren().add(createExpandedSection(roleKey));
            }
        }
    }

    private HBox createRoleCard(String displayText, String roleKey, boolean isSelected) {
        HBox card = new HBox();
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(14, 18, 14, 18));
        card.setMaxWidth(Double.MAX_VALUE);

        String defaultStyle = "-fx-background-color: white; -fx-background-radius: 8; -fx-cursor: hand;";
        String hoverStyle = "-fx-background-color: #f3f0fa; -fx-background-radius: 8; -fx-cursor: hand;";

        card.setStyle(defaultStyle);
        card.setOnMouseEntered(e -> card.setStyle(hoverStyle));
        card.setOnMouseExited(e -> card.setStyle(defaultStyle));

        Label label = new Label(displayText);
        label.setStyle(
            "-fx-text-fill: #1a1a1a;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Radio indicator (hollow when unselected, purple inner dot when selected)
        StackPane radioIcon = new StackPane();
        Circle outer = new Circle(8);
        outer.setFill(Color.TRANSPARENT);
        outer.setStrokeWidth(1.6);

        if (isSelected) {
            outer.setStroke(Color.web("#5b3e96"));
            Circle inner = new Circle(4.2, Color.web("#5b3e96"));
            radioIcon.getChildren().addAll(outer, inner);
        } else {
            outer.setStroke(Color.web("#222222"));
            radioIcon.getChildren().add(outer);
        }

        card.getChildren().addAll(label, spacer, radioIcon);

        card.setOnMouseClicked(e -> {
            selectedRoleKey = roleKey;
            rebuildRoleList();
        });

        return card;
    }

    private VBox createExpandedSection(String roleKey) {
        VBox box = new VBox(12);
        box.setAlignment(Pos.CENTER);

        // Account Dropdown
        ComboBox<String> accountDropdown = new ComboBox<>();
        accountDropdown.setMaxWidth(Double.MAX_VALUE);
        accountDropdown.setPrefHeight(42);
        accountDropdown.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #cbd5e1;" +
            "-fx-border-radius: 8;" +
            "-fx-font-size: 13px;"
        );

        for (Person p : allUsers) {
            if (p.getRole().equalsIgnoreCase(roleKey)) {
                accountDropdown.getItems().add(p.getName() + " (" + p.getId() + ")");
            }
        }
        if (!accountDropdown.getItems().isEmpty()) {
            accountDropdown.getSelectionModel().selectFirst();
        } else {
            accountDropdown.setPromptText("No sample accounts found");
        }

        // Centered "Continue" button
        Button continueBtn = new Button("Continue");
        continueBtn.setDisable(accountDropdown.getItems().isEmpty());
        continueBtn.setStyle(
            "-fx-background-color: white;" +
            "-fx-text-fill: #111111;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10 24;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;"
        );

        continueBtn.setOnAction(e -> {
            String selected = accountDropdown.getValue();
            if (selected == null) return;

            int start = selected.lastIndexOf('(');
            int end = selected.lastIndexOf(')');
            if (start == -1 || end == -1) return;

            String selectedId = selected.substring(start + 1, end);
            Person matchedUser = allUsers.stream()
                .filter(p -> p.getId().equals(selectedId))
                .findFirst()
                .orElse(null);

            if (matchedUser != null && onUserSelected != null) {
                onUserSelected.accept(matchedUser);
            }
        });

        // Divider line separating expanded section from remaining roles
        Region divider = new Region();
        divider.setPrefHeight(1);
        divider.setMaxWidth(Double.MAX_VALUE);
        divider.setStyle("-fx-background-color: #333333;");
        VBox.setMargin(divider, new Insets(4, 0, 4, 0));

        box.getChildren().addAll(accountDropdown, continueBtn, divider);
        return box;
    }

    public void show() {
        stage.setTitle("MMU - Industrial Training Management System");
        stage.setScene(createScene());
        stage.show();
    }
}