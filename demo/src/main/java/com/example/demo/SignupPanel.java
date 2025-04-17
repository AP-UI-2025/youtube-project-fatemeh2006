package com.example.demo;

import controller.AdminController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import model.Database;
import model.NormalUser;
import model.Playlist;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
    private Label signupLabel;

    private static int registeredUsers;



    @FXML
    void backToLoginPage(ActionEvent event) {
        HelloApplication.getMainStage().setScene(HelloApplication.getMainScene());
    }

    public void registration(ActionEvent actionEvent){
        for (int i = 0; i < Database.getInstance().getAllUsers().size(); i++) {
            if(Database.getInstance().getAllUsers().get(i).getUserName().equals(username.getText()))
            {
                errorLabel.setText("SORRY! SOMEONE IS ALREADY USING THIS USERNAME!");
                return;
            }
        }


        Pattern emailPattern=Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$");
        if(!emailPattern.matcher(email.getText()).matches())
        {
            errorLabel.setText("SORRY! YOUR EMAIL IS WRONG!");
            return;
        }


        Pattern phoneNumberPattern=Pattern.compile("^(\\+98|0)9\\d{9}$");
        Matcher matcher=phoneNumberPattern.matcher(phoneNumber.getText());
        if(!matcher.matches())
        {
            errorLabel.setText("SORRY! YOUR PHONE NUMBER IS WRONG!");
            return;
        }

        Database.getInstance().getAllUsers().add(new NormalUser(username.getText(),password.getText(),firstName.getText(),lastName.getText(),email.getText(),phoneNumber.getText(),profile.getText()));
        registeredUsers++;
        Database.getInstance().getAllUsers().get(registeredUsers-1).getUserPlaylists().add(new Playlist("Liked"));
        Database.getInstance().getAllUsers().get(registeredUsers-1).getUserPlaylists().add(new Playlist("Watch Later"));
        signupLabel.setText("YOU ARE REGISTERED NOW!");
        errorLabel.setText("");


        Parent root=new Pane();
        FXMLLoader fxmlLoader=new FXMLLoader(CategoryPanel.class.getResource("categoryPanel.fxml"));
        try {
            root=fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Username neededUsername=new Username();
        neededUsername.setUsername(username.getText());
        //تشکیل یک نمونه برای نگهداری یوزرنیم
        CategoryPanel categoryPanel= fxmlLoader.getController();
        //گرفتن کنترلر پنل کتگوری
        categoryPanel.setNeededUsername(neededUsername);
        //ونهایتا ست کردن یوزرنیم در ان
        Scene categoryScene=new Scene(root,700,700);
        HelloApplication.getMainStage().setScene(categoryScene);



//        return Database.getInstance().getAllUsers().get(registeredUsers-1).getUserId();
    }
}
