package com.example.student_registration_system;

package com.example.courseregistration.util;

import com.example.courseregistration.model.Course;
import com.example.courseregistration.model.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages all application data in-memory.
 * No file I/O is used in this version. Data is hardcoded
 * and resets every time the application is run.
 */
public class DataManager {

    private static final Map<String, Student> students = new HashMap<>();
    private static final Map<String, Course> courses = new HashMap<>();

    /**
     * Called once when the application starts. It populates the
     * data maps with hardcoded student and course information.
     */
    public static void loadData() {
        // Clear any old data (for safety, in case it's called again)
        students.clear();
        courses.clear();

        // 1. Create and store all available courses
        Course java = new Course("CS101", "Introduction to Java");
        Course dataStructures = new Course("CS202", "Data Structures");
        Course dbms = new Course("DB301", "Database Management Systems");
        Course python = new Course("PY101", "Introduction to Python");
        Course web = new Course("WEB404", "Advanced Web Development");

        courses.put(java.getCourseId(), java);
        courses.put(dataStructures.getCourseId(), dataStructures);
        courses.put(dbms.getCourseId(), dbms);
        courses.put(python.getCourseId(), python);
        courses.put(web.getCourseId(), web);


        // 2. Create and store student users
        Student student1 = new Student("s001", "pass123", "Alice Wonderland", "alice@uni.com", "Computer Science", "3");
        Student student2 = new Student("s002", "pass456", "Bob Builder", "bob@uni.com", "Software Engineering", "5");

        students.put(student1.getId(), student1);
        students.put(student2.getId(), student2);


        // 3. Pre-register some courses for students to simulate existing data
        student1.getRegisteredCourses().add(java);
        student1.getRegisteredCourses().add(dbms);
    }

    /**
     * Validates student credentials against the in-memory data.
     * @return The Student object on success, or null on failure.
     */
    public static Student validateUser(String id, String password) {
        Student student = students.get(id);
        if (student != null && student.getPassword().equals(password)) {
            return student;
        }
        return null;
    }

    /**
     * Returns a list of all available courses.
     */
    public static List<Course> getAllCourses() {
        return new ArrayList<>(courses.values());
    }

    /**
     * Returns a list of all students (for the chart).
     */
    public static List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    /**
     * In this in-memory version, this method doesn't need to do anything
     * because changes are not saved to a file.
     */
    public static void saveRegistrations() {
        System.out.println("Data changed in memory. (No file save in this version)");
    }

    /**
     * In this in-memory version, this method doesn't need to do anything
     * because changes are not saved to a file.
     */
    public static void saveStudents() {
        System.out.println("Student profile changed in memory. (No file save in this version)");
    }
}