package com.example.stduent_course_system;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class ProfilePage {
    private final Stage stage;
    private Student student;

    public ProfilePage(Stage stage) {
        this.stage = stage;
        this.student = DataStorage.getStudent();
    }

    public void start() {
        TextField nameField = new TextField(student.getName());
        TextField emailField = new TextField(student.getEmail());
        TextField programField = new TextField(student.getProgram());
        TextField semesterField = new TextField(student.getSemester());

        Button saveBtn = new Button("Save");


        saveBtn.setOnAction(e -> {
            student.setName(nameField.getText());
            student.setEmail(emailField.getText());
            student.setProgram(programField.getText());
            student.setSemester(semesterField.getText());
            DataStorage.saveStudent(student);
            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Profile updated.");
            alert.showAndWait();
        });

        GridPane grid = new GridPane();
        grid.setVgap(10); grid.setHgap(10);
        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Email:"), 0, 1);
        grid.add(emailField, 1, 1);
        grid.add(new Label("Program:"), 0, 2);
        grid.add(programField, 1, 2);
        grid.add(new Label("Semester:"), 0, 3);
        grid.add(semesterField, 1, 3);
        grid.add(saveBtn, 1, 4);

        stage.setScene(new Scene(grid, 400, 300));
        stage.setTitle("com.example.stduent_course_system.Student Profile");
        stage.show();
    }
}
