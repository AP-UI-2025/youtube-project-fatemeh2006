package com.example.demo;

import controller.UserController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import model.Category;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class CategoryPanel implements Initializable {

    @FXML
    private GridPane gridPane;
    @FXML
    private Button submit;

    private  int categoryCounter=0;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ArrayList<Category> allCategories=new ArrayList<>();
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                StackPane stackPane=new StackPane();
                stackPane.setPrefSize(100,100);

                Rectangle cell=new Rectangle(100,100);
                cell.setFill(Color.WHITE);

                Text text=new Text(Category.values()[categoryCounter].toString());
                categoryCounter++;
                text.setFill(Color.BLACK);
                String fontName="Ink Free";
                double fontSize=18.0;
                Font textFont=Font.font(fontName);
                text.setFont(textFont);


                stackPane.getChildren().addAll(cell,text);
                gridPane.add(stackPane,col,row);


                stackPane.setOnMouseClicked(mouseEvent -> {
                    if(allCategories.size()<4)
                    {
                        if (!cell.getFill().equals(Color.LIGHTBLUE)) {
                            cell.setFill(Color.LIGHTBLUE);
                            allCategories.add(Category.valueOf(text.getText()));
                        } else {
                            cell.setFill(Color.WHITE);
                            allCategories.remove(Category.valueOf(text.getText()));
                        }
                    }
                    else
                    {
                        if(cell.getFill().equals(Color.LIGHTBLUE)){
                            cell.setFill(Color.WHITE);
                            allCategories.remove(Category.valueOf(text.getText()));
                        }
                        else{
                            Alert alert = new Alert(Alert.AlertType.INFORMATION);
                            alert.setTitle("ERROR");
                            alert.setContentText("JUST 4 CATEGORY!");
                            alert.show();

                        }


                    }
                });

            }

        }

        submit.setOnMouseClicked(e->{
            if(allCategories.size()==1)
                UserController.chooseCategory(Username.getInstance().getUsername(), allCategories.get(0));
            else if(allCategories.size()==2)
                UserController.chooseCategory(Username.getInstance().getUsername(),allCategories.get(0),allCategories.get(1));
            else if(allCategories.size()==3)
                UserController.chooseCategory(Username.getInstance().getUsername(),allCategories.get(0),allCategories.get(1),allCategories.get(2));
            else if(allCategories.size()==4)
                UserController.chooseCategory(Username.getInstance().getUsername(),allCategories.get(0),allCategories.get(1),allCategories.get(2),allCategories.get(3));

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
    }


}
