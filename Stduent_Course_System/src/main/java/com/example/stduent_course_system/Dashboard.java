package com.example.stduent_course_system;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;




public class Dashboard {
    private Stage stage;

    public Dashboard(Stage stage) {
        this.stage = stage;
    }

    public void start() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));

        Button profileBtn = new Button("View Profile");
        Button registerBtn = new Button("Register for Courses");
        Button viewBtn = new Button("View Registered Courses");
        Button logoutBtn = new Button("Logout");
        Button exitBtn = new Button("Exit");

        // Button actions here...
        vbox.getChildren().addAll(profileBtn, registerBtn, viewBtn, logoutBtn, exitBtn);

        Scene scene = new Scene(vbox, 300, 250);
        stage.setScene(scene);
        stage.setTitle("com.example.stduent_course_system.Dashboard");
        stage.show();
    }
}
