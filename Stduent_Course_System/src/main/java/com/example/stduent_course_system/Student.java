package com.example.stduent_course_system;

public class Student {
    private String name;
    private String email;
    private String program;
    private String semester;

    public Student(String name, String email, String program, String semester) {
        this.name = name;
        this.email = email;
        this.program = program;
        this.semester = semester;
    }

    // Getters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getProgram() { return program; }
    public String getSemester() { return semester; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setProgram(String program) { this.program = program; }
    public void setSemester(String semester) { this.semester = semester; }
}
