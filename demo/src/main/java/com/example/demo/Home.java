package com.example.demo;

import controller.ChannelController;
import controller.UserController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import model.Channel;
import model.Content;


import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Home implements Initializable {

    @FXML
    private TextField SearchBar;

    @FXML
    private GridPane contentGridPane;

    @FXML
    private GridPane channelGridPane;

    @FXML
    private ImageView searchImageView;

    @FXML
    private ImageView homeImageView;

    @FXML
    private ImageView libraryImageView;

    @FXML
    private ImageView subscriptionImageView;

    @FXML
    private ImageView channelImageView;


    Image searchImage=new Image(Paths.get("src/main/resources/Images/img.png").toAbsolutePath().toString());
    Image homeImage=new Image(Paths.get("src/main/resources/Images/home-flat-icon-isolated-on-white-background-free-vector.jpg").toAbsolutePath().toString());
    Image libraryImage=new Image(Paths.get("src/main/resources/Images/images (1).png").toAbsolutePath().toString());
    Image subscriptionImage=new Image(Paths.get("src/main/resources/Images/images (2).png").toAbsolutePath().toString());
    Image channelImage =new Image(Paths.get("src/main/resources/Images/images.png").toAbsolutePath().toString());


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        searchImageView.setImage(searchImage);
        homeImageView.setImage(homeImage);
        libraryImageView.setImage(libraryImage);
        subscriptionImageView.setImage(subscriptionImage);
        channelImageView.setImage(channelImage);

        ArrayList<Content> suggestedContents = UserController.showSuggestedContents(Temp.getInstance().getUsername());

        int row=0,col=0;
        for (Content content:suggestedContents){

            StackPane stackPane=new StackPane();

            Image coverImage = new Image(new File(content.getContentCover()).toURI().toString());
            ImageView coverImageView = new ImageView(coverImage);
            coverImageView.setPreserveRatio(false);
            coverImageView.setFitWidth(200);
            coverImageView.setFitHeight(80);

            stackPane.getChildren().add(coverImageView);

              contentGridPane.add(stackPane, col, row);
              row++;

            stackPane.setOnMouseClicked(mouseEvent -> {

                Temp.getInstance().setWhereAContent("User");

                Temp.getInstance().setDearContentId(content.getContentId());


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
        }

        ArrayList<Channel> channels= ChannelController.getInstance().showChannels();

        int colChannel = 0;
        int rowChannel = 0;

        for (Channel channel : channels) {
            StackPane stackPane = new StackPane();

            Image coverImage = new Image(new File(channel.getChannelCover()).toURI().toString());
            ImageView coverImageView = new ImageView(coverImage);
            coverImageView.setPreserveRatio(false);
            coverImageView.setFitWidth(200);
            coverImageView.setFitHeight(80);

            stackPane.getChildren().add(coverImageView);

            channelGridPane.add(stackPane,colChannel, rowChannel);

            rowChannel++;

                stackPane.setOnMouseClicked(mouseEvent -> {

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


    @FXML
    void searchContentsOrChannels(MouseEvent event) {

        ArrayList<Content> searchedContents = UserController.searchContents(Temp.getInstance().getUsername(), SearchBar.getText());
        ArrayList<Channel> searchedChannels = UserController.searchChannels(Temp.getInstance().getUsername(), SearchBar.getText());

        int row=0,col=0;
        for (Content content:searchedContents){

            StackPane stackPane=new StackPane();

            Image coverImage = new Image(new File(content.getContentCover()).toURI().toString());
            ImageView coverImageView = new ImageView(coverImage);
            coverImageView.setPreserveRatio(false);
            coverImageView.setFitWidth(200);
            coverImageView.setFitHeight(80);

            stackPane.getChildren().add(coverImageView);

            contentGridPane.add(stackPane, col, row);
            row++;

            stackPane.setOnMouseClicked(mouseEvent -> {

                Temp.getInstance().setWhereAContent("User");

                Temp.getInstance().setDearContentId(content.getContentId());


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
        }

        int rowChannel=0;
        for (Channel channel:searchedChannels){

            StackPane stackPane=new StackPane();

            Image coverImage = new Image(new File(channel.getChannelCover()).toURI().toString());
            ImageView coverImageView = new ImageView(coverImage);
            coverImageView.setPreserveRatio(false);
            coverImageView.setFitWidth(200);
            coverImageView.setFitHeight(80);

            Label label=new Label();
            label.setAlignment(Pos.CENTER);
            label.setText(channel.getChannelName());

            stackPane.getChildren().addAll(coverImageView,label);

            channelGridPane.add(stackPane, 0,rowChannel );
            rowChannel++;

            stackPane.setOnMouseClicked(mouseEvent -> {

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
        }
    }

