package ui.components;

import javafx.geometry.*;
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

    // Alternate constructor for screens without user info, just an action button on the right
    public Header(String rightTagText) {
        initBaseStyle();

        VBox titleBox = createTitleBox();
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label rightTagLabel = new Label(rightTagText);
        rightTagLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");

        getChildren().addAll(titleBox, spacer, rightTagLabel);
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
