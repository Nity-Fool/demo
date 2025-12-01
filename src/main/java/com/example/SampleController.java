package com.example;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

public class SampleController {

    @FXML
    private TextArea textArea;

    @FXML
    private ListView<String> listView;

    @FXML
    private ImageView imageView;

    @FXML
    private PieChart pieChart;

    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        // Initialize text area with sample text
        textArea.setText("Lorem ipsum\ndolor sit amet,\nconsectetur adipiscing elit.\nDonec eu justo\nat tortor porta");

        // Initialize ListView with items
        ObservableList<String> items = FXCollections.observableArrayList(
            "Item 1 - Business Person",
            "Item 2 - Technology",
            "Item 3 - Education",
            "Item 4 - Healthcare",
            "Item 5 - Finance"
        );
        listView.setItems(items);

        // Initialize PieChart with data
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
            new PieChart.Data("Category A", 15),
            new PieChart.Data("Category B", 20),
            new PieChart.Data("Category C", 12),
            new PieChart.Data("Category D", 18),
            new PieChart.Data("Category E", 10),
            new PieChart.Data("Category F", 8),
            new PieChart.Data("Category G", 14),
            new PieChart.Data("Category H", 16),
            new PieChart.Data("Category I", 11),
            new PieChart.Data("Category J", 9),
            new PieChart.Data("Category K", 13),
            new PieChart.Data("Category L", 7)
        );
        pieChart.setData(pieChartData);
        pieChart.setLegendVisible(false);

        // Add event handlers to pie chart slices
        pieChartData.forEach(data -> {
            data.getNode().setOnMouseEntered(event -> {
                statusLabel.setText("Function Method Event_OnMouseEntered(MouseEvent event) executed - " + data.getName());
            });
            data.getNode().setOnMouseExited(event -> {
                statusLabel.setText("Function Method Event_OnMouseEntered(MouseEvent event) executed");
            });
        });
    }

    @FXML
    private void handleNew() {
        textArea.clear();
        updateStatus("New file created");
    }

    @FXML
    private void handleOpen() {
        showInfo("Open", "Open file dialog would appear here");
        updateStatus("Open file action triggered");
    }

    @FXML
    private void handleSave() {
        showInfo("Save", "File saved successfully");
        updateStatus("File saved");
    }

    @FXML
    private void handleExit() {
        System.exit(0);
    }

    @FXML
    private void handleCut() {
        String selectedText = textArea.getSelectedText();
        if (!selectedText.isEmpty()) {
            textArea.cut();
            updateStatus("Text cut to clipboard");
        }
    }

    @FXML
    private void handleCopy() {
        String selectedText = textArea.getSelectedText();
        if (!selectedText.isEmpty()) {
            textArea.copy();
            updateStatus("Text copied to clipboard");
        }
    }

    @FXML
    private void handlePaste() {
        textArea.paste();
        updateStatus("Text pasted from clipboard");
    }

    @FXML
    private void handleDocumentation() {
        showInfo("Documentation", "Documentation: This is a sample JavaFX application demonstrating MenuBar, SplitPane, ListView, ImageView, PieChart, and event handling.");
        updateStatus("Documentation opened");
    }

    @FXML
    private void handleSupport() {
        showInfo("Support", "For support, please contact: support@example.com");
        updateStatus("Support information displayed");
    }

    @FXML
    private void handleAbout() {
        showInfo("About Us", "Sample JavaFX Application\nVersion 1.0\nDeveloped for SCD Lab 9");
        updateStatus("About information displayed");
    }

    @FXML
    private void handleVersion() {
        showInfo("Version", "Application Version: 1.0.0\nJavaFX Version: 13");
        updateStatus("Version information displayed");
    }

    @FXML
    private void handleListClick(MouseEvent event) {
        String selected = listView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            updateStatus("Selected: " + selected);
            
            // Try to load a sample image (you can replace with actual images)
            try {
                // For demonstration, we'll create a placeholder
                // In a real application, you would load different images based on selection
                imageView.setImage(null);
                updateStatus("Image for '" + selected + "' would be displayed here");
            } catch (Exception e) {
                updateStatus("No image available for: " + selected);
            }
        }
    }

    private void showInfo(String title, String content) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void updateStatus(String message) {
        statusLabel.setText(message);
    }
}
