package com.example.demo;

import controller.UserController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import model.Category;
import model.NormalUser;
import model.User;

import java.net.URL;
import java.nio.file.Paths;
import java.util.ResourceBundle;

public class Library implements Initializable {

    @FXML
    private ImageView profileImageView;

    @FXML
    private Label userInformation;

    @FXML
    private GridPane playlistGridPane;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    User enteredUser=UserController.showAccountInfo(Username.getInstance().getUsername());

        Image profileImage = null;
        if (enteredUser != null) {
            profileImage = new Image(Paths.get(enteredUser.getProfileCover()).toAbsolutePath().toString());
        }
        profileImageView.setImage(profileImage);
        userInformation.setText((enteredUser != null ? enteredUser.getFirstName() : null) +" "+ (enteredUser != null ? enteredUser.getLastName() : null));
        //وارد صفحه اطلاعات کامل شود تاببند که چند تومان دارد و اینا؟

        for (int col = 0; col < 8; col++) {
            //playlistGridPane.add()
        }






    }
}
