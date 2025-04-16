package com.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SignupPanel {

    @FXML
    private TextField email;

    @FXML
    private Label errorLabel;

    @FXML
    private TextField firstName;

    @FXML
    private TextField lastName;

    @FXML
    private TextField password;

    @FXML
    private TextField phoneNumber;

    @FXML
    private TextField profile;

    @FXML
    private Button submit;

    @FXML
    private TextField username;


    @FXML
    void backToLoginPage(ActionEvent event) {
        HelloApplication.getMainStage().setScene(HelloApplication.getMainScene());
    }


}
