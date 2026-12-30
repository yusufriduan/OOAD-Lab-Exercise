package ui.components;

import javafx.scene.control.Button;

public class CustomButton extends Button {
    public enum Variant {
        PRIMARY, // Blue button for primary actions
        SECONDARY, // Gray button for secondary actions (Switch User)
        DANGER, // Red button for destructive actions (Cancel, Reject)
        DEFAULT // Default button style (can be used for general actions)
    }

    private final String baseStyle;
    private final String hoverStyle;

    public CustomButton(String text, Variant variant) {
        super(text);

        String commonStyle = "-fx-font-size: 13px; -fx-font-weight: bold; -fx-padding: 8 18; -fx-background-radius: 8; -fx-cursor: hand;";

        switch (variant) {
            case PRIMARY:
                baseStyle = commonStyle + "-fx-background-color: #004e9e; -fx-text-fill: white;";
                hoverStyle = commonStyle + "-fx-background-color: #003a75; -fx-text-fill: white;";
                break;
            case SECONDARY:
                baseStyle = commonStyle + "-fx-background-color: transparent; -fx-border-color: white; -fx-border-radius: 8; -fx-text-fill: white;";
                hoverStyle = commonStyle + "-fx-background-color: #1f2c46; -fx-border-color: white; -fx-border-radius: 8; -fx-text-fill: white;";
                break;
            case DANGER:
                baseStyle = commonStyle + "-fx-background-color: #dc2626; -fx-text-fill: white;";
                hoverStyle = commonStyle + "-fx-background-color: #b91c1c; -fx-text-fill: white;";
                break;
            case DEFAULT:
                baseStyle = commonStyle + "-fx-background-color: #4a90e2; -fx-text-fill: white;";
                hoverStyle = commonStyle + "-fx-background-color: #357ab8; -fx-text-fill: white;";
                break;
            default:
                baseStyle = commonStyle + "-fx-background-color: #4a90e2; -fx-text-fill: white;";
                hoverStyle = commonStyle + "-fx-background-color: #357ab8; -fx-text-fill: white;";
                break;
        }

        setStyle(baseStyle);

        setOnMouseEntered(e -> setStyle(hoverStyle));
        setOnMouseExited(e -> setStyle(baseStyle));
    }

    public CustomButton(String text, Variant variant, Runnable onClick) {
        this(text, variant);
        if (onClick != null) {
            setOnAction(e -> onClick.run());
        }
    }
}
