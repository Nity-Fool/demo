package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.MouseEvent;

public class RegistrationController {

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private RadioButton maleRadio;

    @FXML
    private RadioButton femaleRadio;

    @FXML
    private TextField mobileField;

    @FXML
    private TextArea addressArea;

    @FXML
    private void handleSubmit() {
        // Get values from form
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String gender = maleRadio.isSelected() ? "Male" : (femaleRadio.isSelected() ? "Female" : "");
        String mobile = mobileField.getText().trim();
        String address = addressArea.getText().trim();

        // Validation
        if (firstName.isEmpty() || lastName.isEmpty() || gender.isEmpty() || 
            mobile.isEmpty() || address.isEmpty()) {
            showAlert("Validation Error", "Please fill in all fields!");
            return;
        }

        // Validate mobile number (basic validation)
        if (!mobile.matches("\\d{10,15}")) {
            showAlert("Validation Error", "Please enter a valid mobile number (10-15 digits)!");
            return;
        }

        // Create data object to pass to confirmation page
        RegistrationData data = new RegistrationData(firstName, lastName, gender, mobile, address);
        
        try {
            // Navigate to confirmation page with data
            App.setRootWithData("confirmation", data);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Failed to navigate to confirmation page");
        }
    }

    @FXML
    private void handleReset() {
        firstNameField.clear();
        lastNameField.clear();
        maleRadio.setSelected(false);
        femaleRadio.setSelected(false);
        mobileField.clear();
        addressArea.clear();
        
        showInfo("Reset", "Form has been reset successfully!");
    }

    @FXML
    private void handleViewSample() {
        try {
            App.setRoot("sample");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Failed to open sample page");
        }
    }

    @FXML
    private void onSubmitHover(MouseEvent event) {
        Button btn = (Button) event.getSource();
        btn.setStyle("-fx-background-color: #2980b9; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5; -fx-cursor: hand; -fx-padding: 10 30 10 30; -fx-font-size: 14px;");
    }

    @FXML
    private void onSubmitExit(MouseEvent event) {
        Button btn = (Button) event.getSource();
        btn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5; -fx-cursor: hand; -fx-padding: 10 30 10 30; -fx-font-size: 14px;");
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void showInfo(String title, String content) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
