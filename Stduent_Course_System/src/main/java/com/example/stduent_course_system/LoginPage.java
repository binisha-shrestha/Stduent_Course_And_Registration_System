package com.example.stduent_course_system;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class LoginPage {
    public void start(Stage stage) {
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

