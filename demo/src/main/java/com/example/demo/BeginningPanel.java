package com.example.demo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import model.Database;
import model.User;

import java.io.IOException;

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
        if(username.getText().equals("Admin56") && password.getText().equals("saieH1356")){
            //این مورد برای ورود ادمین متعاقبا نوشته خواهد شد!
        }
        errorMessage.setText("SORRY YOU HAVE TO SIGNUP FIRST!");
    }
    @FXML
    public void signup(ActionEvent actionEvent) {
        Parent root=new Pane();
        FXMLLoader fxmlLoader = new FXMLLoader(SignupPanel.class.getResource("SignupPanel.fxml"));
        try {
            root=fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Scene signupScene=new Scene(root,700,700);
        HelloApplication.getMainStage().setScene(signupScene);
    }



}
