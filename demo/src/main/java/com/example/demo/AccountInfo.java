package com.example.demo;

import controller.UserController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.User;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AccountInfo implements Initializable {

    @FXML
    private Label credit;

    @FXML
    private Label email;

    @FXML
    private TextField increaseCredit;

    @FXML
    private TextField newPassword;

    @FXML
    private TextField newUsername;

    @FXML
    private Label password;

    @FXML
    private Label phoneNumber;

    @FXML
    private Button submit;

    @FXML
    private Label username;

    @FXML
    private Label situationLabel;

    @FXML
    private Button exit;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        User newUser= UserController.showAccountInfo(Temp.getInstance().getUsername());

        if(newUser!=null){

            username.setText("Username: "+newUser.getUserName());
            password.setText("Password: "+newUser.getPassword());
            email.setText("Email: "+newUser.getEmail());
            phoneNumber.setText("Phone Number: "+newUser.getPhoneNumber());
            credit.setText("Credit: "+String.valueOf(newUser.getCredit()));
        }

        submit.setOnMouseClicked(mouseEvent -> {

            if(newUsername!=null)
                UserController.editAccountInfo(Temp.getInstance().getUsername(),"N",newUsername.getText());
            if(newPassword!=null)
                UserController.editAccountInfo(Temp.getInstance().getUsername(),"P",newPassword.getText());

            UserController.increaseCredit(Double.parseDouble(increaseCredit.getText()),Temp.getInstance().getUsername());

            if (newUser != null) {
                credit.setText("New balance: "+newUser.getCredit());
            }

            situationLabel.setText("Successfully changed!");

        });

        exit.setOnMouseClicked(mouseEvent -> {

            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Library.class.getResource("library.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene libraryScene=new Scene(root,700,700);
            HelloApplication.getMainStage().setScene(libraryScene);

        });


    }
}
