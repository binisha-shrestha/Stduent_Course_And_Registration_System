package com.example.stduent_course_system;

import javafx.collections.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ViewCoursesPage {
    private final Stage stage;

    public ViewCoursesPage(Stage stage) {
        this.stage = stage;
    }

    public void start() {
        ObservableList<String> courses = FXCollections.observableArrayList(DataStorage.getRegisteredCourses());

        ListView<String> listView = new ListView<>(courses);
        Button deleteBtn = new Button("Delete Selected");

        deleteBtn.setOnAction(e -> {
            String selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                courses.remove(selected);
                DataStorage.deleteCourse(selected);
            }
        });

        VBox vbox = new VBox(10, listView, deleteBtn);
        vbox.setPadding(new javafx.geometry.Insets(20));

        stage.setScene(new Scene(vbox, 300, 300));
        stage.setTitle("Registered Courses");
        stage.show();
    }
}
