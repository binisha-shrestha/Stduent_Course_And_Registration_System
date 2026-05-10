package com.example.stduent_course_system;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
//        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
//        stage.setScene(scene);
//        stage.show();



        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));

        Button profileBtn = new Button("View Profile");
        Button registerBtn = new Button("Register for Courses");
        Button viewBtn = new Button("View Registered Courses");
        Button logoutBtn = new Button("Logout");
        Button exitBtn = new Button("Exit");

        // Button actions here...
        vbox.getChildren().addAll(profileBtn, registerBtn, viewBtn, logoutBtn, exitBtn);

        //Scene scene = new Scene(vbox, 300, 250);
        stage.setScene(scene);
        //stage.setTitle("com.example.stduent_course_system.Dashboard");
        //stage.show();

        {
            Label userLabel = new Label("Username:");
            TextField userField = new TextField();
            PasswordField passField = new PasswordField();
            Button loginBtn = new Button("Login");

            GridPane grid = new GridPane();
            grid.setPadding(new Insets(20));
            grid.setVgap(10); grid.setHgap(10);
            grid.add(userLabel, 0, 0);
            grid.add(userField, 1, 0);
            grid.add(new Label("Password:"), 0, 1);
            grid.add(passField, 1, 1);
            grid.add(loginBtn, 1, 2);

            loginBtn.setOnAction(e -> {
                if (userField.getText().equals("student") && passField.getText().equals("1234")) {
                    new Dashboard(stage).start();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Invalid credentials!").showAndWait();
                }
            });

            Scene scene = new Scene(grid, 300, 200);
            stage.setScene(scene);
            stage.setTitle("Login Page");
            stage.show();
        }




    }






    public static void main(String[] args) {

        launch();

    }
}