package com.example.demo;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class PublishContent implements Initializable {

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
    private RadioButton isExclusive;

    @FXML
    private TextField owner;

    @FXML
    private Button podcastButton;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
