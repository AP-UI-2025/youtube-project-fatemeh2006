package com.example.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    private  static Stage mainStage;
    private  static Scene mainScene;

    public static Stage getMainStage() {
        return mainStage;
    }

    public static Scene getMainScene() {
        return mainScene;
    }

//    public static void setMainScene(Scene mainScene) {
//        HelloApplication.mainScene = mainScene;
//    }

    @Override
    public void start(Stage stage) throws IOException {


        FXMLLoader fxmlLoader = new FXMLLoader(BeginningPanel.class.getResource("BeginningPanel.fxml"));
        mainScene = new Scene(fxmlLoader.load(), 700, 700);
        mainStage=new Stage();
        mainStage.setTitle("Hello!");
        mainStage.setScene(mainScene);
        mainStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}