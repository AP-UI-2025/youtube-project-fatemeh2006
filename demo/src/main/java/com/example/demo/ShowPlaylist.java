package com.example.demo;

import controller.UserController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import model.Content;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class ShowPlaylist implements Initializable {

    @FXML
    private ImageView addContentImageView;

    @FXML
    private GridPane contentGridPane;

    @FXML
    private Button exitButton;


    @FXML
    private Label playlistID;


    Image addContentImage=new Image(Paths.get("src/main/resources/Images/images (3).png").toAbsolutePath().toString());

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        ArrayList<Content> playlistContent=UserController.showChosenPlaylist(Temp.getInstance().getUsername(), Temp.getInstance().getPlaylistID());

        playlistID.setText("playlist ID: "+ Temp.getInstance().getPlaylistID());
        addContentImageView.setImage(addContentImage);

        int i = 0;
        for (int row = 0; row < 5; row++) {
            if (i == playlistContent.size())
                break;
            else {
                for (int col = 0; col < 5; col++) {
                    if (i < playlistContent.size()) {
                        Image coverImage = new Image(new File(playlistContent.get(i).getContentCover()).toURI().toString());
                        ImageView coverImageView = new ImageView(coverImage);
                        coverImageView.setPreserveRatio(true);
                        coverImageView.setFitWidth(200);
                        coverImageView.setFitHeight(80);
                        contentGridPane.add(coverImageView, col, row);

                        int finalI = i;
                        i++;
                        coverImageView.setOnMouseClicked(mouseEvent -> {

                            Temp.getInstance().setWhereAContent("User");

                            Temp.getInstance().setDearContentId(playlistContent.get(finalI).getContentId());


                            Parent root;
                            FXMLLoader fxmlLoader=new FXMLLoader(ShowVideoContent.class.getResource("ShowVideoContent.fxml"));

                            try {
                                root=fxmlLoader.load();
                            } catch (IOException e) {
                                throw new RuntimeException(e);
                            }

                            Scene showVideoContentScene=new Scene(root,700,700);
                            HelloApplication.getMainStage().setScene(showVideoContentScene);



                        });

                    } else
                        break;
                }
            }
        }

        addContentImageView.setOnMouseClicked(mouseEvent -> {

            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(AddContentToPlaylist.class.getResource("AddContentToPlaylist.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }


            Scene addContentToPlaylistScene=new Scene(root,700,700);
            HelloApplication.getMainStage().setScene(addContentToPlaylistScene);



        });

        exitButton.setOnMouseClicked(mouseEvent -> {

            if(Temp.getInstance().getChooseSpecialPlaylistPlace().equals("C")){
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

            else {

                Parent root;
                FXMLLoader fxmlLoader=new FXMLLoader(Library.class.getResource("library.fxml"));

                try {
                    root=fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }


                Scene libraryScene=new Scene(root,700,700);
                HelloApplication.getMainStage().setScene(libraryScene);

            }

        });
    }
}
