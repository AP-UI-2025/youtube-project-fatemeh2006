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
import javafx.scene.control.TextField;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class CreatePlaylist implements Initializable {


    @FXML
    private TextField playlistName;

    @FXML
    private Button submitButton;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        String userType= UserController.normalOrPremium(Username.getInstance().getUsername());

        submitButton.setOnMouseClicked(mouseEvent -> {

            //برای کاربر نرمال
            if(userType.equals("normal")){
                boolean canMade;

                   canMade=NormalUserController.getInstance().createPlaylist(Username.getInstance().getChoosePlaylistPlace(), Username.getInstance().getUsername(),playlistName.getText());

                   //اگر قادر به ساخت پلی لیست نبود
                   if(!canMade)
                   {

                       //بستگی دارد در لایبری پلی لیست بسازیم
                       if(Username.getInstance().getChoosePlaylistPlace().equals("U")){

                           Parent root;
                           FXMLLoader fxmlLoader=new FXMLLoader(Library.class.getResource("library.fxml"));

                           try {
                               root=fxmlLoader.load();
                           } catch (IOException e) {
                               throw new RuntimeException(e);
                           }

                           Scene libraryScene=new Scene(root,700,700);
                           HelloApplication.getMainStage().setScene(libraryScene);

                       }

                       //یا در چنل
                       else {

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


                   }

                   //و اگر قادر به ساخت پلی لیست باشیم
                   else {

                       //بستگی داره توی لایبرری باشیم
                       if(Username.getInstance().getChoosePlaylistPlace().equals("U")) {
                           Parent root;
                           FXMLLoader fxmlLoader=new FXMLLoader(Library.class.getResource("library.fxml"));

                           try {
                               root=fxmlLoader.load();
                           } catch (IOException e) {
                               throw new RuntimeException(e);
                           }

                           Scene libraryScene=new Scene(root,700,700);
                           HelloApplication.getMainStage().setScene(libraryScene);

                       }

                       //یا در چنل
                       else {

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

                   }
            }


            //و برای کاربر پرمیوم
            else {
                boolean canMade;

                canMade = PremiumUserController.getInstance().createPlaylist(Username.getInstance().getChoosePlaylistPlace(), Username.getInstance().getUsername(), playlistName.getText());

                //اگر قادر به ساخت پلی لیست نباشیم
                if (!canMade) {


                    //بستگی دارد در لایبری پلی لیست بسازیم
                    if(Username.getInstance().getChoosePlaylistPlace().equals("U")){

                        Parent root;
                        FXMLLoader fxmlLoader=new FXMLLoader(Library.class.getResource("library.fxml"));

                        try {
                            root=fxmlLoader.load();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }

                        Scene libraryScene=new Scene(root,700,700);
                        HelloApplication.getMainStage().setScene(libraryScene);

                    }

                    //یا در چنل
                    else {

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


                }

                //واگر قادر به ساخت پلی لیست باشیم
                else{

                    //بستگی داره توی لایبرری باشیم
                    if(Username.getInstance().getChoosePlaylistPlace().equals("U")) {
                        Parent root;
                        FXMLLoader fxmlLoader=new FXMLLoader(Library.class.getResource("library.fxml"));

                        try {
                            root=fxmlLoader.load();
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }

                        Scene libraryScene=new Scene(root,700,700);
                        HelloApplication.getMainStage().setScene(libraryScene);

                    }

                    //یا در چنل
                    else {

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

                }

            }

        });

    }
}
