package com.example.student_registration_system;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Course {

    
        private final StringProperty courseId;
        private final StringProperty courseName;

        public Course(String courseId, String courseName) {
            this.courseId = new SimpleStringProperty(courseId);
            this.courseName = new SimpleStringProperty(courseName);
        }

        public String getCourseId() { return courseId.get(); }
        public StringProperty courseIdProperty() { return courseId; }

        public String getCourseName() { return courseName.get(); }
        public StringProperty courseNameProperty() { return courseName; }

        @Override
        public String toString() {
            return getCourseName(); // Used by ComboBox/ListView
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Course course = (Course) obj;
            return getCourseId().equals(course.getCourseId());
        }

        @Override
        public int hashCode() {
            return getCourseId().hashCode();
        }
}



