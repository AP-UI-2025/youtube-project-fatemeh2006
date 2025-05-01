package com.example.demo;

import controller.NormalUserController;
import controller.PremiumUserController;
import controller.UserController;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import model.Content;

import java.io.File;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ResourceBundle;



public class ShowPodcastContent implements Initializable {

    @FXML
    private Button Exit;

    @FXML
    private ImageView addContentToPlaylistImageView;

    @FXML
    private ImageView commentImageView;

    @FXML
    private Label contentCaption;

    @FXML
    private Label contentCategory1;

    @FXML
    private Label contentID1;

    @FXML
    private Label contentName1;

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

    private MediaPlayer mediaPlayer;

    public static boolean isLiked;

    Image play = new Image(Paths.get("src/main/resources/Images/images (5).png").toAbsolutePath().toString());
    Image pause = new Image(Paths.get("src/main/resources/Images/images (4).png").toAbsolutePath().toString());
    ;
    Image whiteHeart = new Image(Paths.get("src/main/resources/Images/images (7).png").toAbsolutePath().toString());
    Image redHeart = new Image(Paths.get("src/main/resources/Images/images (8).png").toAbsolutePath().toString());
    Image comment = new Image(Paths.get("src/main/resources/Images/comment-logo-icon-sign-symbol-design-free-vector.jpg").toAbsolutePath().toString());
    Image report = new Image(Paths.get("src/main/resources/Images/images (6).png").toAbsolutePath().toString());
    Image addContentImage = new Image(Paths.get("src/main/resources/Images/images (3).png").toAbsolutePath().toString());

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        likeImageView.setImage(whiteHeart);
        isLiked = false;
        commentImageView.setImage(comment);
        reportImageView.setImage(report);
        addContentToPlaylistImageView.setImage(addContentImage);

        String userType = UserController.normalOrPremium(Temp.getInstance().getUsername());

        Content content;
        String path;

        if (userType.equals("normal"))
            content = NormalUserController.getInstance().playContent(Temp.getInstance().getUsername(), Temp.getInstance().getDearContentId());

        else
            content = PremiumUserController.getInstance().playContent(Temp.getInstance().getUsername(), Temp.getInstance().getDearContentId());

        if (content != null) {

            contentName1.setText("Name: " + content.getContentName());
            contentID1.setText("ID: " + content.getContentId());
            contentCategory1.setText("Category: " + content.getContentCategory());
            contentPublishDate.setText("Publish Date: " + content.getPublishDate());
            contentView.setText("View: " + content.getViewCount());
            contentCaption.setText("Caption: " + content.getContentCaption());


            path = new File(content.getContentLink()).toURI().toString();
            Media media = new Media(path);
            mediaPlayer = new MediaPlayer(media);
            mediaView.setMediaPlayer(mediaPlayer);



        }
    }
}
