package ui.components;

import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import model.*;

public class Header extends HBox {
    // Dashboard header with title, subtitle, user info, and switch user button
    public Header(Person currentUser, Runnable onLogout) {
        initBaseStyle();

        VBox titleBox = createTitleBox();
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label userLabel = new Label(currentUser.getName() + " (" + currentUser.getRole() + ")");
        userLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");

        CustomButton switchBtn = new CustomButton("Switch User", CustomButton.Variant.SECONDARY);
        switchBtn.setOnAction(e -> {
            if (onLogout != null) {
                onLogout.run();
            }
        });

        HBox rightBox = new HBox(14, userLabel, switchBtn);
        rightBox.setAlignment(Pos.CENTER_RIGHT);
        getChildren().addAll(titleBox, spacer, rightBox);
    }

    // Alternate constructor for pages that require a right-aligned tag, subtitle, and optional action node (like a button)
    public Header(String rightTagText, String rightSubtitleText, Node rightActionNode) {
        initBaseStyle();

        Label rightTagLabel = new Label(rightTagText);
        Label rightTagSubtitle = new Label(rightSubtitleText);
        rightTagLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
        rightTagSubtitle.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        VBox leftBox = new VBox(2, rightTagLabel, rightTagSubtitle);
        leftBox.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        getChildren().addAll(leftBox, spacer);
        if (rightActionNode != null) {
            getChildren().add(rightActionNode);
        }
    }

    private void initBaseStyle() {
        setAlignment(Pos.CENTER_LEFT);
        setPadding(new Insets(16, 24, 16, 24));
        setStyle(
            "-fx-background-color: #19243A;" +
            "-fx-background-radius: 12;" +
            "-fx-border-radius: 12;"
        );
    }

    private VBox createTitleBox() {
        Label title = new Label("Industrial Training Management System");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        Label subtitle = new Label("MMU Industrial Training Portal");
        subtitle.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");

        VBox titleBox = new VBox(2, title, subtitle);
        titleBox.setAlignment(Pos.CENTER_LEFT);
        return titleBox;
    }
}
