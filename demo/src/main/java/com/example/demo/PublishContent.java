package com.example.demo;

import controller.ChannelController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import model.BroadcastFormat;
import model.BroadcastQuality;
import model.Category;

import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.util.ResourceBundle;

public class PublishContent implements Initializable {

    @FXML
    private ChoiceBox<Category> categoryBox;

    @FXML
    private TextField contentCaption;

    @FXML
    private TextField contentCover;

    @FXML
    private TextField contentDuration;

    @FXML
    private TextField contentLink;

    @FXML
    private TextField contentName;

    @FXML
    private Button exitButton;

    @FXML
    private RadioButton isExclusive;

    @FXML
    private RadioButton notExclusive;

    @FXML
    private TextField owner;

    @FXML
    private Button podcastButton;

    @FXML
    private ChoiceBox<Category> liveStreamCategoryBox;


    @FXML
    private TextField liveStreamCover;

    @FXML
    private RadioButton liveStreamIsExclusive;

    @FXML
    private TextField liveStreamName;

    @FXML
    private RadioButton liveStreamNotExclusive;

    @FXML
    private TextField liveStreamSubtitle;

    @FXML
    private Button liveStreamButton;

    @FXML
    private TextField liveStreamDuration;

    @FXML
    private TextField liveStreamLink;

    @FXML
    private Button normalVideoButton;

    @FXML
    private ChoiceBox<Category> normalVideoCategoryBox;

    @FXML
    private TextField normalVideoCover;

    @FXML
    private TextField normalVideoDuration;

    @FXML
    private RadioButton normalVideoIsExclusive;

    @FXML
    private TextField normalVideoLink;

    @FXML
    private TextField normalVideoName;


    @FXML
    private TextField normalVideoCaption;

    @FXML
    private RadioButton normalVideoNotExclusive;

    @FXML
    private TextField normalVideoSubtitle;


    @FXML
    private ChoiceBox<BroadcastQuality> qualityBox;

    @FXML
    private ChoiceBox<BroadcastFormat> formatBox;

    @FXML
    private DatePicker scheduledDate;

    @FXML
    private TextField shortVideoAudioTitle;

    @FXML
    private Button shortVideoButton;

    @FXML
    private ChoiceBox<Category> shortVideoCategoryBox;

    @FXML
    private TextField shortVideoCover;

    @FXML
    private TextField shortVideoDuration;

    @FXML
    private RadioButton shortVideoIsExclusive;

    @FXML
    private TextField shortVideoLink;

    @FXML
    private TextField shortVideoName;


    @FXML
    private TextField shortVideoCaption;

    @FXML
    private TextField liveStreamCaption;

    @FXML
    private RadioButton shortVideoNotExclusive;

    @FXML
    private TextField shortVideoSubtitle;

    @FXML
    private Label situationLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        ToggleGroup podcastGroup=new ToggleGroup();
        isExclusive.setToggleGroup(podcastGroup);
        notExclusive.setToggleGroup(podcastGroup);

        categoryBox.getItems().addAll(Category.TRAVEL,Category.TECHNOLOGY,Category.GAME,Category.HISTORY,Category.MUSIC,Category.SOCIETY,Category.LIVE,Category.NEWS,Category.PODCAST);
        categoryBox.setValue(Category.NEWS);


        ToggleGroup normalVideoGroup=new ToggleGroup();
        normalVideoIsExclusive.setToggleGroup(normalVideoGroup);
        normalVideoNotExclusive.setToggleGroup(normalVideoGroup);

        normalVideoCategoryBox.getItems().addAll(Category.TRAVEL,Category.TECHNOLOGY,Category.GAME,Category.HISTORY,Category.MUSIC,Category.SOCIETY,Category.LIVE,Category.NEWS,Category.PODCAST);
        normalVideoCategoryBox.setValue(Category.NEWS);

        formatBox.getItems().addAll(BroadcastFormat.MKV,BroadcastFormat.WMV,BroadcastFormat.MOV,BroadcastFormat.MP4);
        formatBox.setValue(BroadcastFormat.MP4);

        qualityBox.getItems().addAll(BroadcastQuality.LOW,BroadcastQuality.MID,BroadcastQuality.HIGH);
        qualityBox.setValue(BroadcastQuality.HIGH);


        ToggleGroup shortVideoGroup=new ToggleGroup();
        shortVideoIsExclusive.setToggleGroup(shortVideoGroup);
        shortVideoNotExclusive.setToggleGroup(shortVideoGroup);

        shortVideoCategoryBox.getItems().addAll(Category.TRAVEL,Category.TECHNOLOGY,Category.GAME,Category.HISTORY,Category.MUSIC,Category.SOCIETY,Category.LIVE,Category.NEWS,Category.PODCAST);
        shortVideoCategoryBox.setValue(Category.NEWS);


        ToggleGroup liveStreamGroup=new ToggleGroup();
        liveStreamIsExclusive.setToggleGroup(liveStreamGroup);
        liveStreamNotExclusive.setToggleGroup(liveStreamGroup);

        liveStreamCategoryBox.getItems().addAll(Category.TRAVEL,Category.TECHNOLOGY,Category.GAME,Category.HISTORY,Category.MUSIC,Category.SOCIETY,Category.LIVE,Category.NEWS,Category.PODCAST);
        liveStreamCategoryBox.setValue(Category.NEWS);


        podcastButton.setOnMouseClicked(mouseEvent -> {

            Duration duration=null;

            try {
                double seconds = Double.parseDouble(contentDuration.getText());
                if (seconds < 0) throw new NumberFormatException("Negative value");
                duration = Duration.ofSeconds((long) seconds);
            } catch (NumberFormatException e) {
                System.out.println("Invalid duration input: " + e.getMessage());
            }


            ChannelController.getInstance().addPodcast(Temp.getInstance().getUsername(),isExclusive.isSelected(),contentName.getText(),contentCaption.getText(),duration,categoryBox.getValue(),contentLink.getText(),contentCover.getText(),owner.getText());
            situationLabel.setText("Podcast Successfully added!");

        });

        normalVideoButton.setOnMouseClicked(mouseEvent -> {

            Duration duration=null;

            try {
                double seconds = Double.parseDouble(normalVideoDuration.getText());
                if (seconds < 0) throw new NumberFormatException("Negative value");
                duration = Duration.ofSeconds((long) seconds);
            } catch (NumberFormatException e) {
                System.out.println("Invalid duration input: " + e.getMessage());
            }

            ChannelController.getInstance().addNormalVideo(Temp.getInstance().getUsername(),normalVideoIsExclusive.isSelected(),normalVideoName.getText(),normalVideoCaption.getText(),duration,normalVideoCategoryBox.getValue(),normalVideoLink.getText(),normalVideoCover.getText(),normalVideoSubtitle.getText(),formatBox.getValue(),qualityBox.getValue());
            situationLabel.setText("NormalVideo Successfully added!");
        });

        shortVideoButton.setOnMouseClicked(mouseEvent -> {

            Duration duration=null;

            try {
                double seconds = Double.parseDouble(shortVideoDuration.getText());
                if (seconds < 0) throw new NumberFormatException("Negative value");
                duration = Duration.ofSeconds((long) seconds);
            } catch (NumberFormatException e) {
                System.out.println("Invalid duration input: " + e.getMessage());
            }

            ChannelController.getInstance().addShortVideo(Temp.getInstance().getUsername(),shortVideoIsExclusive.isSelected(),shortVideoName.getText(),shortVideoCaption.getText(),duration,shortVideoCategoryBox.getValue(),shortVideoLink.getText(),shortVideoCover.getText(),shortVideoSubtitle.getText(),shortVideoAudioTitle.getText());
            situationLabel.setText("ShortVideo Successfully added!");

        });

        liveStreamButton.setOnMouseClicked(mouseEvent -> {

            Duration duration=null;

            try {
                double seconds = Double.parseDouble(liveStreamDuration.getText());
                if (seconds < 0) throw new NumberFormatException("Negative value");
                duration = Duration.ofSeconds((long) seconds);
            } catch (NumberFormatException e) {
                System.out.println("Invalid duration input: " + e.getMessage());
            }

            ChannelController.getInstance().addLiveStream(Temp.getInstance().getUsername(), liveStreamIsExclusive.isSelected(),liveStreamName.getText(),liveStreamCaption.getText(),duration,liveStreamCategoryBox.getValue(),liveStreamLink.getText(),liveStreamCover.getText(),liveStreamSubtitle.getText(),scheduledDate.getValue());
            situationLabel.setText("LiveStream Successfully added!");

        });

        exitButton.setOnMouseClicked(mouseEvent -> {
            Parent root;
            FXMLLoader fxmlLoader=new FXMLLoader(UserChannel.class.getResource("UserChannel.fxml"));

            try {
                root=fxmlLoader.load();
            } catch (IOException e1) {
                throw new RuntimeException(e1);
            }

            Scene userChannelScene=new Scene(root,700,700);
            HelloApplication.getMainStage().setScene(userChannelScene);


    });


    }
}
