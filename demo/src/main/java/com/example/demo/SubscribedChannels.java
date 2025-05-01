package com.example.demo;

import controller.ChannelController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import model.Channel;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class SubscribedChannels implements Initializable {

    @FXML
    private GridPane channelGridPane;

    @FXML
    private ImageView channelImageView;

    @FXML
    private ImageView homeImageView;

    @FXML
    private ImageView libraryImageView;

    @FXML
    private ImageView subscriptionImageView;


    Image homeImage=new Image(Paths.get("src/main/resources/Images/home-flat-icon-isolated-on-white-background-free-vector.jpg").toAbsolutePath().toString());
    Image libraryImage=new Image(Paths.get("src/main/resources/Images/images (1).png").toAbsolutePath().toString());
    Image subscriptionImage=new Image(Paths.get("src/main/resources/Images/images (2).png").toAbsolutePath().toString());
    Image channelImage =new Image(Paths.get("src/main/resources/Images/images.png").toAbsolutePath().toString());

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        ArrayList<Channel> subscribedChannels= ChannelController.getInstance().showSubscription(Temp.getInstance().getUsername());

        int col=0;
        for (Channel channel:subscribedChannels){
            VBox vBox=new VBox();

            Image coverImage = new Image(new File(channel.getChannelCover()).toURI().toString());
            ImageView coverImageView = new ImageView(coverImage);
            coverImageView.setPreserveRatio(true);
            coverImageView.setFitWidth(200);
            coverImageView.setFitHeight(80);

            Label label=new Label();
            label.setAlignment(Pos.CENTER);
            label.setText(channel.getChannelName());

            vBox.getChildren().addAll(coverImageView,label);

            channelGridPane.add(vBox, col,0 );
            col++;

            vBox.setOnMouseClicked(mouseEvent -> {

                Temp.getInstance().setWhereAChannel("User");

                Temp.getInstance().setChannelId(channel.getChannelId());

                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(ShowAChannel.class.getResource("ShowAChannel.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }

                Scene showAChannelScene=new Scene(root,700,700);
                HelloApplication.getMainStage().setScene(showAChannelScene);

            });
        }


        homeImageView.setImage(homeImage);
        libraryImageView.setImage(libraryImage);
        subscriptionImageView.setImage(subscriptionImage);
        channelImageView.setImage(channelImage);


        homeImageView.setOnMouseClicked(mouseEvent -> {
            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Home.class.getResource("Home.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene homeScene=new Scene(root,700,700);
            HelloApplication.getMainStage().setScene(homeScene);
        });

        libraryImageView.setOnMouseClicked(mouseEvent -> {


            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(Library.class.getResource("library.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            Scene libraryScene=new Scene(root,700,700);
            HelloApplication.getMainStage().setScene(libraryScene);

        });

        channelImageView.setOnMouseClicked(mouseEvent -> {

            if(!Temp.getInstance().getIsChannelMade())
            {
                Temp.getInstance().setChannelMade(true);
                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(CreateUserChannel.class.getResource("CreateUserChannel.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }


                Scene CreateUserChannelScene=new Scene(root,700,700);
                HelloApplication.getMainStage().setScene(CreateUserChannelScene);
            }
            else{
                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(UserChannel.class.getResource("UserChannel.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }


                Scene UserChannelScene=new Scene(root,700,700);
                HelloApplication.getMainStage().setScene(UserChannelScene);
            }


        });


    }
}
