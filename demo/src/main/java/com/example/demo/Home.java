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
import javafx.scene.layout.VBox;
import model.Channel;
import model.Content;
import model.Database;
import model.User;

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

        int i = 0;
        for (int row = 0; row < 2; row++) {

            if (i == suggestedContents.size())
                break;
            else {
                for (int col = 0; col < 6; col++) {
                    if (i < suggestedContents.size()) {
                        Image coverImage = new Image(new File(suggestedContents.get(i).getContentCover()).toURI().toString());
                        ImageView coverImageView = new ImageView(coverImage);
                        coverImageView.setPreserveRatio(true);
                        coverImageView.setFitWidth(200);
                        coverImageView.setFitHeight(80);
                        contentGridPane.add(coverImageView, col, row);
                        int finalI = i;
                       i++;

                        coverImageView.setOnMouseClicked(mouseEvent -> {

                            Temp.getInstance().setDearContentId(suggestedContents.get(finalI).getContentId());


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

        ArrayList<Channel> channels= ChannelController.getInstance().showChannels();

            int col=0;
            for (Channel channel:channels){

                VBox vBox=new VBox();

                Image coverImage = new Image(new File(channels.get(col).getChannelCover()).toURI().toString());
                ImageView coverImageView = new ImageView(coverImage);
                coverImageView.setPreserveRatio(true);
                coverImageView.setFitWidth(200);
                coverImageView.setFitHeight(80);

                Label label=new Label();
                label.setAlignment(Pos.CENTER);
                label.setText(channel.getChannelName());

                vBox.getChildren().addAll(coverImageView,label);

                channelGridPane.add(vBox, 0,col );
                col++;

                vBox.setOnMouseClicked(mouseEvent -> {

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

        int i = 0;
        for (int row = 0; row < 2; row++) {
            if (i == searchedContents.size()) break;
            else {
                for (int col = 0; col < 5; col++) {

                    if (i < searchedContents.size()) {
                        Image coverImage = new Image(new File(searchedContents.get(i).getContentCover()).toURI().toString());
                        ImageView coverImageView = new ImageView(coverImage);
                        coverImageView.setPreserveRatio(true);
                        coverImageView.setFitWidth(200);
                        coverImageView.setFitHeight(80);
                        contentGridPane.add(coverImageView, col, row);
                        i++;

                        coverImageView.setOnMouseClicked(mouseEvent -> {
                            //نوشتن این اتفاقات بماند برای بعد
                        });
                    } else break;
                }

            }


        }

        int col=0;
        for (Channel channel:searchedChannels){

            VBox vBox=new VBox();

            Image coverImage = new Image(new File(searchedChannels.get(i).getChannelCover()).toURI().toString());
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

