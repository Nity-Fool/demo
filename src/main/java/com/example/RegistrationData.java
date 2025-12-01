package com.example;

public class RegistrationData {
    private String firstName;
    private String lastName;
    private String gender;
    private String mobile;
    private String address;

    public RegistrationData(String firstName, String lastName, String gender, String mobile, String address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.mobile = mobile;
        this.address = address;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

    public String getMobile() {
        return mobile;
    }

    public String getAddress() {
        return address;
    }
}
