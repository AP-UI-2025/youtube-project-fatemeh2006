package com.example.demo;

import controller.NormalUserController;
import controller.PremiumUserController;
import controller.UserController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AddContentToPlaylist implements Initializable {

    @FXML
    private TextField contentID;

    @FXML
    private TextField playlistID;

    @FXML
    private Button submit;

    @FXML
    private Label situationLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        String userType=UserController.normalOrPremium(Temp.getInstance().getUsername());

        submit.setOnMouseClicked(mouseEvent -> {

            if(userType.equals("normal")){
                boolean canAdd;
                canAdd=NormalUserController.getInstance().addContentToPlaylist(Temp.getInstance().getUsername(),Long.parseLong(playlistID.getText()) ,Long.parseLong(contentID.getText()));

                if(!canAdd){
                    situationLabel.setText("Sorry!");
                }
                else{

                    Temp.getInstance().setPlaylistID(Long.parseLong(playlistID.getText()));

                    Parent root;
                    FXMLLoader fxmlLoader=new FXMLLoader(ShowPlaylist.class.getResource("ShowPlaylist.fxml"));

                    try {
                        root=fxmlLoader.load();
                    } catch (IOException e1) {
                        throw new RuntimeException(e1);
                    }


                    Scene showPlaylistScene=new Scene(root,700,700);
                    HelloApplication.getMainStage().setScene(showPlaylistScene);
                }
            }

            else{
                boolean canAdd;
                canAdd= PremiumUserController.getInstance().addContentToPlaylist(Temp.getInstance().getUsername(), Long.parseLong(playlistID.getText()),Long.parseLong(contentID.getText()));

                if(!canAdd){
                    situationLabel.setText("Sorry!");
                }
                else{

                    Temp.getInstance().setPlaylistID(Long.parseLong(playlistID.getText()));

                    Parent root;
                    FXMLLoader fxmlLoader=new FXMLLoader(ShowPlaylist.class.getResource("ShowPlaylist.fxml"));

                    try {
                        root=fxmlLoader.load();
                    } catch (IOException e1) {
                        throw new RuntimeException(e1);
                    }


                    Scene showPlaylistScene=new Scene(root,700,700);
                    HelloApplication.getMainStage().setScene(showPlaylistScene);
                }
            }


        });

    }
}
