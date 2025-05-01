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
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import model.Channel;
import model.Playlist;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class ShowAChannel implements Initializable {

    @FXML
    private Label channelCaption;

    @FXML
    private ImageView channelCoverImageView;

    @FXML
    private Label channelID;

    @FXML
    private Label channelName;

    @FXML
    private Button exitButton;

    @FXML
    private Label follwerLabel;

    @FXML
    private GridPane playlistGridPane;

    @FXML
    private Label owner;

    @FXML
    private Button subscribe;

    public static boolean isSubscribed;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        Channel channel= ChannelController.getInstance().showChosenChannel(Temp.getInstance().getChannelId());

        follwerLabel.setText("Subscribers: "+channel.getFollowers().size());
        isSubscribed=false;
        channelName.setText("Name: "+channel.getChannelName());
        channelID.setText("ID: "+channel.getChannelId());
        channelCaption.setText("Caption: "+channel.getChannelCaption());
        owner.setText("Channel owner: "+channel.getOwner().getUserName());

        Image conerImage=new Image(Paths.get(channel.getChannelCover()).toAbsolutePath().toString());
        channelCoverImageView.setImage(conerImage);

        subscribe.setOnMouseClicked(mouseEvent -> {

            if(!isSubscribed) {
                ChannelController.getInstance().subscribeChannel(Temp.getInstance().getUsername(), Temp.getInstance().getChannelId());
                follwerLabel.setText("Subscribers: "+channel.getFollowers().size());
                isSubscribed=true;
            }

            else{
                ChannelController.getInstance().unSubscribeChannel(Temp.getInstance().getUsername(), Temp.getInstance().getChannelId());
                follwerLabel.setText("Subscribers: "+channel.getFollowers().size());
                isSubscribed=false;
            }

        });

        ArrayList<Playlist> playlists=new ArrayList<>();

        for (Playlist playlist:channel.getChannelPlaylists()){
            playlists.add(playlist);
        }

        int col=0;
        for (Playlist playlist:playlists){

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

        exitButton.setOnMouseClicked(mouseEvent -> {

            if(Temp.getInstance().getWhereAChannel().equals("User"))
            {
                Parent root;

                FXMLLoader fxmlLoader=new FXMLLoader(Home.class.getResource("Home.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }

                Scene homeScene=new Scene(root,700,700);
                HelloApplication.getMainStage().setScene(homeScene);
            }

            else{

                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(AdminPanel.class.getResource("AdminPanel.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }

                Scene adminPanelScene=new Scene(root,700,700);
                HelloApplication.getMainStage().setScene(adminPanelScene);

            }


        });




    }
}
