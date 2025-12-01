package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ConfirmationController {

    @FXML
    private Label firstNameLabel;

    @FXML
    private Label lastNameLabel;

    @FXML
    private Label genderLabel;

    @FXML
    private Label mobileLabel;

    @FXML
    private Label addressLabel;

    private RegistrationData data;

    public void setData(RegistrationData data) {
        this.data = data;
        displayData();
    }

    private void displayData() {
        if (data != null) {
            firstNameLabel.setText(data.getFirstName());
            lastNameLabel.setText(data.getLastName());
            genderLabel.setText(data.getGender());
            mobileLabel.setText(data.getMobile());
            addressLabel.setText(data.getAddress());
        }
    }

    @FXML
    private void handleBack() {
        try {
            App.setRoot("registration");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleViewSample() {
        try {
            App.setRoot("sample");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
