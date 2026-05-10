module com.example.stduent_course_system {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.stduent_course_system to javafx.fxml;
    exports com.example.stduent_course_system;
}