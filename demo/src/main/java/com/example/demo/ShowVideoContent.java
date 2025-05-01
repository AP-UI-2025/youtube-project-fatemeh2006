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
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import javafx.util.Duration;
import java.util.ResourceBundle;


import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.image.ImageView;
import javafx.scene.media.MediaView;
import model.Content;

public class ShowVideoContent implements Initializable {


    @FXML
    private Button Exit;

    @FXML
    private ImageView addContentToPlaylistImageView;

    @FXML
    private ImageView commentImageView;

    @FXML
    private Label contentCaption;

    @FXML
    private Label contentCategory;

    @FXML
    private Label contentID;

    @FXML
    private Label contentName;

    @FXML
    private Label contentPublishDate;

    @FXML
    private Label contentView;

    @FXML
    private Label likeCount;

    @FXML
    private ImageView likeImageView;

    @FXML
    private MediaView mediaView;

    @FXML
    private ImageView playOrPuaseImageView;

    @FXML
    private ImageView reportImageView;

    @FXML
    private Label situationLabel;

    @FXML
    private Slider slider;

    public boolean isPlaying;
    public boolean isLiked;

    static MediaPlayer mediaPlayer;

    Image play=new Image(Paths.get("src/main/resources/Images/images (5).png").toAbsolutePath().toString());
    Image pause=new Image(Paths.get("src/main/resources/Images/images (4).png").toAbsolutePath().toString());;
    Image whiteHeart=new Image(Paths.get("src/main/resources/Images/images (7).png").toAbsolutePath().toString());
    Image redHeart=new Image(Paths.get("src/main/resources/Images/images (8).png").toAbsolutePath().toString());
    Image comment=new Image(Paths.get("src/main/resources/Images/comment-logo-icon-sign-symbol-design-free-vector.jpg").toAbsolutePath().toString());
    Image report=new Image(Paths.get("src/main/resources/Images/images (6).png").toAbsolutePath().toString());
    Image addContentImage=new Image(Paths.get("src/main/resources/Images/images (3).png").toAbsolutePath().toString());



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        likeImageView.setImage(whiteHeart);
        isLiked=false;
        commentImageView.setImage(comment);
        reportImageView.setImage(report);
        addContentToPlaylistImageView.setImage(addContentImage);

        String userType= UserController.normalOrPremium(Temp.getInstance().getUsername());

        Content content;
        String path;

        if(userType.equals("normal"))
           content= NormalUserController.getInstance().playContent(Temp.getInstance().getUsername(), Temp.getInstance().getDearContentId());

        else
            content= PremiumUserController.getInstance().playContent(Temp.getInstance().getUsername(),Temp.getInstance().getDearContentId());

        if(content!=null) {

            contentName.setText("Name: "+content.getContentName());
            contentID.setText("ID: "+content.getContentId());
            contentCategory.setText("Category: "+content.getContentCategory());
            contentPublishDate.setText("Publish Date: "+content.getPublishDate());
            contentView.setText("View: "+content.getViewCount());
            contentCaption.setText("Caption: "+content.getContentCaption());


            path=new File(content.getContentLink()).toURI().toString();
            Media media=new Media(path);
            mediaPlayer=new MediaPlayer(media);
            mediaView.setMediaPlayer(mediaPlayer);

            mediaPlayer.setOnReady(()->{
                slider.setMax(mediaPlayer.getTotalDuration().toSeconds());
            });

            mediaPlayer.currentTimeProperty().addListener((obsT,oldTime,newTime) ->{
                slider.setValue(newTime.toSeconds());
            });

            mediaPlayer.setOnEndOfMedia(()->{
                mediaPlayer.seek(Duration.ZERO);
                mediaPlayer.pause();
                playOrPuaseImageView.setImage(play);
            });

            mediaPlayer.play();
            playOrPuaseImageView.setImage(pause);

            playOrPuaseImageView.setOnMouseClicked(mouseEvent -> {

                if(mediaPlayer!=null){
                    if(!isPlaying){
                        playOrPuaseImageView.setImage(pause);
                        mediaPlayer.play();;
                        isPlaying=true;
                    }
                    else{
                        playOrPuaseImageView.setImage(play);
                        mediaPlayer.pause();
                        isPlaying=false;
                    }
                }

            });

            slider.setOnMouseClicked(mouseEvent -> {

                if(mediaPlayer!=null){
                    mediaPlayer.seek(Duration.seconds(slider.getValue()));
                }

            });


            likeImageView.setOnMouseClicked(mouseEvent -> {

                if(!isLiked){
                    likeImageView.setImage(redHeart);
                    isLiked=true;

                    UserController.likeContent(Temp.getInstance().getUsername(),Temp.getInstance().getDearContentId());
                    likeCount.setText("Like: "+content.getLikeCount());

                }
                else{
                    likeImageView.setImage(whiteHeart);
                    isLiked=false;

                    UserController.unLikeContent(Temp.getInstance().getUsername(),Temp.getInstance().getDearContentId());
                    likeCount.setText("Like: "+content.getLikeCount());


                }

            });

            addContentToPlaylistImageView.setOnMouseClicked(mouseEvent -> {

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




        }

        else
            situationLabel.setText("Sorry you are not allowed to see this video! It is exclusive");


        Exit.setOnMouseClicked(mouseEvent -> {

            if (Temp.getInstance().getWhereAContent().equals("User")) {
                Parent root;
                FXMLLoader fxmlLoader = new FXMLLoader(Home.class.getResource("Home.fxml"));

                try {
                    root = fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }


                Scene homeScene = new Scene(root, 700, 700);
                HelloApplication.getMainStage().setScene(homeScene);
            } else {

                Parent root;
                FXMLLoader fxmlLoader = new FXMLLoader(AdminPanel.class.getResource("AdminPanel.fxml"));

                try {
                    root = fxmlLoader.load();
                } catch (IOException e1) {
                    throw new RuntimeException(e1);
                }


                Scene adminPanelhomeScene = new Scene(root, 700, 700);
                HelloApplication.getMainStage().setScene(adminPanelhomeScene);
            }



        });





    }
}
