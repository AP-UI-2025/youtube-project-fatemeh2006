package com.example.demo;

import controller.AdminController;
import controller.ChannelController;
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
import javafx.scene.layout.StackPane;
import model.Content;
import model.Report;
import model.User;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class AdminPanel implements Initializable {

    @FXML
    private Label accountInfo;

    @FXML
    private GridPane contentsGridPane;

    @FXML
    private Button logoutButton;

    @FXML
    private Button popularChannels;

    @FXML
    private Button popularContents;

    @FXML
    private GridPane reportsGridPane;

    @FXML
    private GridPane userGridPnae;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        accountInfo.setText(String.valueOf(AdminController.getInstance().accountInfo()));

        ArrayList<Content> allContents=AdminController.getInstance().showAllContents();
        ArrayList<User> allUsers=AdminController.getInstance().showAllUsers();
        ArrayList<Report> allReport=AdminController.getInstance().showAllReports();

        int userRow=0;
        for (User user: allUsers){

            StackPane stackPane=new StackPane();

            Image profileImage=new Image(Paths.get(user.getProfileCover()).toAbsolutePath().toString());
            ImageView profileImageView=new ImageView();
            profileImageView.setImage(profileImage);
            profileImageView.setPreserveRatio(false);
            profileImageView.setFitWidth(200);
            profileImageView.setFitHeight(100);

            stackPane.getChildren().add(profileImageView);

            userGridPnae.add(stackPane,0,userRow);
            userRow++;

            stackPane.setOnMouseClicked(mouseEvent -> {

                Temp.getInstance().setWhereAChannel("Admin");

                Temp.getInstance().setChannelId(user.getUserChannel().getChannelId());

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

        int contentRow=0;
        for (Content content:allContents){

            StackPane stackPane=new StackPane();

            Image image=new Image(Paths.get(content.getContentLink()).toAbsolutePath().toString());
            ImageView imageView=new ImageView(image);
            imageView.setPreserveRatio(false);
            imageView.setFitWidth(200);
            imageView.setFitHeight(100);

            stackPane.getChildren().add(imageView);

            contentsGridPane.add(stackPane,0,contentRow);
            contentRow++;

            stackPane.setOnMouseClicked(mouseEvent -> {

                Temp.getInstance().setWhereAContent("Admin");

                if(ChannelController.getInstance().contentType(content.getContentId()).equals("Podcast")){

                    Parent root;
                    FXMLLoader fxmlLoader=new FXMLLoader(ShowPodcastContent.class.getResource("ShowPodcastContent.fxml"));

                    try {
                        root=fxmlLoader.load();
                    } catch (IOException e1) {
                        throw new RuntimeException(e1);
                    }

                    Scene showPodcastContentScene=new Scene(root,700,700);
                    HelloApplication.getMainStage().setScene(showPodcastContentScene);

                }

                else{
                    Parent root;
                    FXMLLoader fxmlLoader=new FXMLLoader(ShowVideoContent.class.getResource("ShowVideoContent.fxml"));

                    try {
                        root=fxmlLoader.load();
                    } catch (IOException e1) {
                        throw new RuntimeException(e1);
                    }

                    Scene showVideoContentScene=new Scene(root,700,700);
                    HelloApplication.getMainStage().setScene(showVideoContentScene);
                }

            });

        }

        int reportRow=0;
        for (Report report:allReport){

            StackPane stackPane=new StackPane();

            Label label=new Label();
            label.setText(report.getReportCaption());

            stackPane.getChildren().add(label);

            reportsGridPane.add(stackPane,0,reportRow);
            reportRow++;

            stackPane.setOnMouseClicked(mouseEvent -> {



            });
        }



    }
}
