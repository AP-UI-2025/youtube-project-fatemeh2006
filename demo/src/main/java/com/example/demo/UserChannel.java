package com.example.demo;

import controller.ChannelController;
import controller.UserController;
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
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import model.Playlist;
import model.User;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class UserChannel implements Initializable {

    @FXML
    private Label channelCaption;

    @FXML
    private ImageView channelCoverImageView;

    @FXML
    private Label channelID;

    @FXML
    private Label channelName;

    @FXML
    private GridPane follwerssGridPane;

    @FXML
    private GridPane playlistGridPane;

    @FXML
    private ImageView homeImageView;

    @FXML
    private ImageView libraryImageView;

    @FXML
    private ImageView subscriptionImageView;

    @FXML
    private ImageView channelImageView;


    @FXML
    private Label followerCount;

    @FXML
    private Button publishButton;


    Image addPlaylistImage =new Image(Paths.get("src/main/resources/Images/images (3).png").toAbsolutePath().toString());
    Image homeImage=new Image(Paths.get("src/main/resources/Images/home-flat-icon-isolated-on-white-background-free-vector.jpg").toAbsolutePath().toString());
    Image libraryImage=new Image(Paths.get("src/main/resources/Images/images (1).png").toAbsolutePath().toString());
    Image subscriptionImage=new Image(Paths.get("src/main/resources/Images/images (2).png").toAbsolutePath().toString());
    Image channelImage =new Image(Paths.get("src/main/resources/Images/images.png").toAbsolutePath().toString());

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        homeImageView.setImage(homeImage);
        libraryImageView.setImage(libraryImage);
        subscriptionImageView.setImage(subscriptionImage);
        channelImageView.setImage(channelImage);


        User enteredUser= UserController.showAccountInfo(Temp.getInstance().getUsername());

        Image channelCover;
        if (enteredUser != null) {
            channelCover = new Image(Paths.get(enteredUser.getUserChannel().getChannelCover()).toAbsolutePath().toString());
            channelCoverImageView.setImage(channelCover);
        }

        if (enteredUser != null) {
            channelID.setText("Channel ID: "+enteredUser.getUserChannel().getChannelId());
        }

        if (enteredUser != null) {
            channelName.setText("Channel name: "+enteredUser.getUserChannel().getChannelName());
        }

        if (enteredUser!=null){
            channelCaption.setText("Channel caption: "+enteredUser.getUserChannel().getChannelCaption());
        }

        if(enteredUser!=null){
            followerCount.setText("You have "+enteredUser.getUserChannel().getFollowers().size()+" followers!");
        }

        ArrayList<Playlist> channelPlaylist= ChannelController.getInstance().showChannelPlaylist(Temp.getInstance().getUsername());

        int col=0;

        for (Playlist playlist:channelPlaylist){

            StackPane stackPane = new StackPane();
            Label label = new Label();
            label.setText(playlist.getPlaylistName());
            label.setTextFill(Color.GRAY);
            stackPane.setAlignment(Pos.BOTTOM_RIGHT);
            stackPane.getChildren().add(label);
            playlistGridPane.add(label, col, 0);
            col++;


            label.setOnMouseClicked(mouseEvent -> {

                Temp.getInstance().setPlaylistID(playlist.getPlaylistId());
                Temp.getInstance().setChooseSpecialPlaylistPlace("C");

                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(ShowPlaylist.class.getResource("ShowPlaylist.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }


                Scene showPlaylistScene=new Scene(root,700,700);
                HelloApplication.getMainStage().setScene(showPlaylistScene);

            });

        }

        VBox vBox=new VBox();

        ImageView addPlaylistImageView=new ImageView();
        addPlaylistImageView.setImage(addPlaylistImage);
        addPlaylistImageView.setFitHeight(50.0);
        addPlaylistImageView.setFitWidth(50.0);

        Label label=new Label("Add Playlist");
        label.setTextFill(Color.GRAY);

        vBox.getChildren().addAll(addPlaylistImageView,label);
        vBox.setAlignment(Pos.CENTER);
        playlistGridPane.add(vBox,col,0);


        addPlaylistImageView.setOnMouseClicked(mouseEvent -> {

            Parent root;

            Temp.getInstance().setChoosePlaylistPlace("C");

            FXMLLoader fxmlLoader=new FXMLLoader(CreatePlaylist.class.getResource("CreatePlaylist.fxml"));



            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }


            Scene createPlaylistScene=new Scene(root,700,700);
            HelloApplication.getMainStage().setScene(createPlaylistScene);



        });


        ArrayList<User> followers;
        followers=ChannelController.getInstance().showChannelSubscribers(Temp.getInstance().getUsername());

        int follwerRow=0;
        for (User user:followers){

            StackPane stackPane=new StackPane();

            Image image=new Image(Paths.get(user.getProfileCover()).toAbsolutePath().toString());
            ImageView profile=new ImageView();
            addPlaylistImageView.setImage(image);
            addPlaylistImageView.setFitHeight(50.0);
            addPlaylistImageView.setFitWidth(50.0);

            stackPane.getChildren().add(profile);

            follwerssGridPane.add(stackPane,0,follwerRow);


        }

        publishButton.setOnMouseClicked(mouseEvent -> {

            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(PublishContent.class.getResource("PublishContent.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene publishContentScene=new Scene(root,700,700);
            HelloApplication.getMainStage().setScene(publishContentScene);


    });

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
            FXMLLoader fxmlLoader=new FXMLLoader(Home.class.getResource("library.fxml"));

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
