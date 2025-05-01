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
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.ResourceBundle;

public class GetPremium implements Initializable {

    @FXML
    private Button buyBronzeButton;

    @FXML
    private Button buyGoldButton;

    @FXML
    private Button buySilverButton;

    @FXML
    private ImageView channelImageView;

    @FXML
    private ImageView homeImageView;

    @FXML
    private Button increaceCreditButton;

    @FXML
    private ImageView libraryImageView;

    @FXML
    private Label situationLabel;

    @FXML
    private ImageView subscriptionImageView;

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

        String userType=UserController.normalOrPremium(Temp.getInstance().getUsername());

        buyGoldButton.setOnMouseClicked(mouseEvent -> {
            boolean canBuy;

            if(userType.equals("normal")){
                 canBuy=NormalUserController.getInstance().getPremium(Temp.getInstance().getUsername(),"GOLD");
                if(canBuy) {
                    situationLabel.setText("Operation was successful!");
                    situationLabel.setTextFill(Color.GREEN);
                }
                else {
                    situationLabel.setText("You need to increase your credit!");
                    situationLabel.setTextFill(Color.RED);
                }
            }

            else if(userType.equals("premium")){
                canBuy= PremiumUserController.getInstance().getPremium(Temp.getInstance().getUsername(),"GOLD");
                if(canBuy) {
                    situationLabel.setText("Operation was successful!");
                    situationLabel.setTextFill(Color.GREEN);
                }
                else {
                    situationLabel.setText("You need to increase your credit!");
                    situationLabel.setTextFill(Color.RED);
                }
            }
        });

        buySilverButton.setOnMouseClicked(mouseEvent -> {
            boolean canBuy;

            if(userType.equals("normal")){
                canBuy=NormalUserController.getInstance().getPremium(Temp.getInstance().getUsername(),"SILVER");
                if(canBuy) {
                    situationLabel.setText("Operation was successful!");
                    situationLabel.setTextFill(Color.GREEN);
                }
                else {
                    situationLabel.setText("You need to increase your credit!");
                    situationLabel.setTextFill(Color.RED);
                }
            }

            else if(userType.equals("premium")){
                canBuy=PremiumUserController.getInstance().getPremium(Temp.getInstance().getUsername(),"SILVER");
                if(canBuy) {
                    situationLabel.setText("Operation was successful!");
                    situationLabel.setTextFill(Color.GREEN);
                }
                else {
                    situationLabel.setText("You need to increase your credit!");
                    situationLabel.setTextFill(Color.RED);
                }
            }
        });

        buyBronzeButton.setOnMouseClicked(mouseEvent -> {
            boolean canBuy;

            if(userType.equals("normal")){
                canBuy=NormalUserController.getInstance().getPremium(Temp.getInstance().getUsername(),"BRONZE");
                if(canBuy) {
                    situationLabel.setText("Operation was successful!");
                    situationLabel.setTextFill(Color.GREEN);
                }
                else {
                    situationLabel.setText("You need to increase your credit!");
                    situationLabel.setTextFill(Color.RED);
                }
            }
            else if(userType.equals("premium")){
                canBuy=PremiumUserController.getInstance().getPremium(Temp.getInstance().getUsername(), "BRONZE");
                if(canBuy) {
                    situationLabel.setText("Operation was successful!");
                    situationLabel.setTextFill(Color.GREEN);
                }
                else {
                    situationLabel.setText("You need to increase your credit!");
                    situationLabel.setTextFill(Color.RED);
                }
            }

        });

        increaceCreditButton.setOnMouseClicked(mouseEvent -> {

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
}
