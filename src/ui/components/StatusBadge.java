package ui.components;

import javafx.scene.control.Label;
import javafx.geometry.Insets;

public class StatusBadge extends Label {
    public StatusBadge(String status) {
        super(status);
        setPadding(new Insets(4, 8, 4, 8));
        setStyle("-fx-background-color: " + getStatusColor(status) + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 4;");
    }

    private String getStatusColor(String status) {
        if (status == null) return "#6b7280"; // Gray for null status
        
        switch (status.trim().toLowerCase()) {
            case "pending":
            case "revision required":
                return "#f59e0b"; // Amber
            case "accepted":
            case "approved":
            case "reviewed":
            case "completed":
            case "submitted":
                return "#10b981"; // Green
            case "rejected":
            case "cancelled":
            case "full":
                return "#ef4444"; // Red
            case "haven't submitted":
            default:
                return "#6b7280"; // Gray for unknown status
        }
    }
}