package ui.components;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class NavTab extends HBox {
    private final List<Button> tabButtons = new ArrayList<>();
    private final String activeStyle = "-fx-background-color: #004e9e; -fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 6; -fx-cursor: hand;";
    private final String inactiveStyle = "-fx-background-color: transparent; -fx-text-fill: #334155; -fx-font-size: 13px; -fx-padding: 8 16; -fx-background-radius: 6; -fx-cursor: hand;";

    public NavTab(String[] tabs, Consumer<String> onTabSelected) {
        setSpacing(8);
        setPadding(new Insets(10, 20, 10, 20));
        setStyle("-fx-background-color: #f1f5f9; -fx-border-color: #cbd5e1; -fx-border-width: 0 0 1 0;");

        for (int i = 0; i < tabs.length; i++) {
            String tabName = tabs[i];
            Button btn = new Button(tabName);
            btn.setStyle(i == 0 ? activeStyle : inactiveStyle);

            btn.setOnAction(e -> {
                setActiveTab(tabName);
                if (onTabSelected != null) {
                    onTabSelected.accept(tabName);
                }
            });

            tabButtons.add(btn);
            getChildren().add(btn);
        }
    }

    public void setActiveTab(String activeTabName) {
        for (Button btn : tabButtons) {
            if (btn.getText().equals(activeTabName))
                btn.setStyle(activeStyle);
            else
                btn.setStyle(inactiveStyle);
        }
    }
}
