package com.example.stduent_course_system;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class RegisterCoursePage {
    private final Stage stage;
    private final String[] courses = {"Java", "DBMS", "Python", "Networking", "AI"};

    public RegisterCoursePage(Stage stage) {
        this.stage = stage;
    }

    public void start() {
        VBox vbox = new VBox(10);
        vbox.setPadding(new javafx.geometry.Insets(15));

        Label label = new Label("Select Courses:");
        ListView<String> courseList = new ListView<>();
        courseList.getItems().addAll(courses);
        courseList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        Button regBtn = new Button("Register");
        regBtn.setOnAction(e -> {
            for (String course : courseList.getSelectionModel().getSelectedItems()) {
                DataStorage.registerCourse(course);
            }
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Courses Registered!");
            alert.showAndWait();
        });

        vbox.getChildren().addAll(label, courseList, regBtn);

        stage.setScene(new Scene(vbox, 300, 300));
        stage.setTitle("Register Courses");
        stage.show();
    }
}
