package com.example.demo;

import controller.ChannelController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class CreateUserChannel implements Initializable {

    @FXML
    private TextField channelCaption;

    @FXML
    private TextField channelCover;

    @FXML
    private TextField channelName;

    @FXML
    private Button submitButton;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        submitButton.setOnMouseClicked(mouseEvent -> {
            ChannelController.getInstance().createChannel(Username.getInstance().getUsername(),channelName.getText(),channelCaption.getText(),channelCover.getText());


                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(UserChannel.class.getResource("UserChannel.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }


                Scene UserChannelScene=new Scene(root,700,700);
                HelloApplication.getMainStage().setScene(UserChannelScene);


        });


    }
}