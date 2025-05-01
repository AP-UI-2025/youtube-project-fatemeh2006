package com.example.demo;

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

public class Library implements Initializable {

    @FXML
    private ImageView profileImageView;

    @FXML
    private Label userInformation;

    @FXML
    private GridPane playlistGridPane;

    @FXML
    private ImageView channelImageView;

    @FXML
    private ImageView homeImageView;

    @FXML
    private ImageView libraryImageView;

    @FXML
    private ImageView subscriptionImageView;

    @FXML
    private Button getPremiumButton;


    @FXML
    private Button logoutButton;


    @FXML
    private Button edit;

    Image addPlaylistImage =new Image(Paths.get("src/main/resources/Images/images (3).png").toAbsolutePath().toString());
    Image homeImage=new Image(Paths.get("src/main/resources/Images/home-flat-icon-isolated-on-white-background-free-vector.jpg").toAbsolutePath().toString());
    Image libraryImage=new Image(Paths.get("src/main/resources/Images/images (1).png").toAbsolutePath().toString());
    Image subscriptionImage=new Image(Paths.get("src/main/resources/Images/images (2).png").toAbsolutePath().toString());
    Image channelImage =new Image(Paths.get("src/main/resources/Images/images.png").toAbsolutePath().toString());

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        User enteredUser=UserController.showAccountInfo(Temp.getInstance().getUsername());

        homeImageView.setImage(homeImage);
        libraryImageView.setImage(libraryImage);
        subscriptionImageView.setImage(subscriptionImage);
        channelImageView.setImage(channelImage);


        Image profileImage = null;
        if (enteredUser != null) {
            profileImage = new Image(Paths.get(enteredUser.getProfileCover()).toAbsolutePath().toString());
        }
        profileImageView.setImage(profileImage);
        userInformation.setText((enteredUser != null ? enteredUser.getFirstName() : null) +" "+ (enteredUser != null ? enteredUser.getLastName() : null));

        edit.setOnMouseClicked(mouseEvent -> {

            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(AccountInfo.class.getResource("AccountInfo.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene accountInfoScene=new Scene(root,700,700);
            HelloApplication.getMainStage().setScene(accountInfoScene);

        });

        ArrayList<Playlist> allUserPlaylist=UserController.showPlaylists(Temp.getInstance().getUsername());

        int col=0;

            for (Playlist playlist : allUserPlaylist) {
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
                    Temp.getInstance().setChooseSpecialPlaylistPlace("U");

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

                       Temp.getInstance().setChoosePlaylistPlace("U");

                       FXMLLoader fxmlLoader=new FXMLLoader(CreatePlaylist.class.getResource("CreatePlaylist.fxml"));



                       try {
                           root=fxmlLoader.load();
                       } catch (IOException e1) {
                           throw new RuntimeException(e1);
                       }


                       Scene createPlaylistScene=new Scene(root,700,700);
                       HelloApplication.getMainStage().setScene(createPlaylistScene);


                   });

                   getPremiumButton.setOnMouseClicked(mouseEvent -> {

                       Parent root;
                       FXMLLoader fxmlLoader=new FXMLLoader(Home.class.getResource("GetPremium.fxml"));

                       try {
                           root=fxmlLoader.load();
                       } catch (IOException e1) {
                           throw new RuntimeException(e1);
                       }


                       Scene getPremiumScene=new Scene(root,700,700);
                       HelloApplication.getMainStage().setScene(getPremiumScene);

                   });

                   logoutButton.setOnMouseClicked(mouseEvent -> {

                       Parent root;
                       FXMLLoader fxmlLoader=new FXMLLoader(BeginningPanel.class.getResource("BeginningPanel.fxml"));

                       try {
                           root=fxmlLoader.load();
                       } catch (IOException e1) {
                           throw new RuntimeException(e1);
                       }

                       Temp.getInstance().setUsername(null);
                       Temp.getInstance().setChannelMade(false);
                       Scene beginningScene=new Scene(root,700,700);
                       HelloApplication.getMainStage().setScene(beginningScene);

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

        subscriptionImageView.setOnMouseClicked(mouseEvent -> {

            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(SubscribedChannels.class.getResource("SubscribedChannels.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene subscribedChannelsScene=new Scene(root,700,700);
            HelloApplication.getMainStage().setScene(subscribedChannelsScene);

        });

        channelImageView.setOnMouseClicked(mouseEvent -> {

            if (!Temp.getInstance().getIsChannelMade()) {

                Temp.getInstance().setChannelMade(true);

                Parent root;
                FXMLLoader fxmlLoader = new FXMLLoader(CreateUserChannel.class.getResource("CreateUserChannel.fxml"));

                try {
                    root = fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }


                Scene CreateUserChannelScene = new Scene(root, 700, 700);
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
