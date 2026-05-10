package com.example.stduent_course_system;

import java.io.*;
import java.util.*;

public class DataStorage {
    private static final String COURSE_FILE = "courses.txt";
    private static Student student = new Student("John Doe", "john@example.com", "CS", "5");

    public static Student getStudent() {
        return student;
    }

    public static void saveStudent(Student s) {
        student = s;
    }

    public static void registerCourse(String course) {
        try (FileWriter writer = new FileWriter(COURSE_FILE, true)) {
            writer.write(course + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> getRegisteredCourses() {
        List<String> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(COURSE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) list.add(line);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void deleteCourse(String courseToDelete) {
        List<String> courses = getRegisteredCourses();
        courses.removeIf(course -> course.equals(courseToDelete));

        try (FileWriter writer = new FileWriter(COURSE_FILE)) {
            for (String course : courses) writer.write(course + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
