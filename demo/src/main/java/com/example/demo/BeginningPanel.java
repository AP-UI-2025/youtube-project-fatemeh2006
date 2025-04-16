package com.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.Database;
import model.User;

public class BeginningPanel {

    @FXML
    private Label errorMessage;

    @FXML
    private TextField password;

    @FXML
    private Button signupButton;

    @FXML
    private Button submit;

    @FXML
    private TextField username;

    public void login(ActionEvent actionEvent){
        for(User user: Database.getInstance().getAllUsers()){
            if(user.getUserName().equals(username.getText()) && user.getPassword().equals(password.getText()) && !user.getIsBaned())
            {
                errorMessage.setText("YOU CAN LOGIN!");
                   return;
            }
        }
        System.out.println(22);
        errorMessage.setText("SORRY YOU HAVE TO SIGNUP FIRST!");
    }



}
