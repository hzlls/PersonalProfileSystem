package com.mycompany.profileapp.model;

import java.io.Serializable;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class ProfileBean implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // Private attributes
    private int id;
    private String studentId;
    private String name;
    private String program;
    private String email;
    private String hobbies;
    private String introduction;
    
    // Email validation pattern
    private static final String EMAIL_PATTERN = 
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private static final Pattern pattern = Pattern.compile(EMAIL_PATTERN);
    
    // Default constructor
    public ProfileBean() {
    }
    
    // Getters and Setters with validation
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty");
        }
        this.studentId = studentId.trim();
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name.trim();
    }
    
    public String getProgram() {
        return program;
    }
    
    public void setProgram(String program) {
        if (program == null || program.trim().isEmpty()) {
            throw new IllegalArgumentException("Program cannot be empty");
        }
        this.program = program.trim();
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        
        // Email format validation
        Matcher matcher = pattern.matcher(email.trim());
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        this.email = email.trim();
    }
    
    public String getHobbies() {
        return hobbies;
    }
    
    public void setHobbies(String hobbies) {
        if (hobbies == null || hobbies.trim().isEmpty()) {
            throw new IllegalArgumentException("Hobbies cannot be empty");
        }
        this.hobbies = hobbies.trim();
    }
    
    public String getIntroduction() {
        return introduction;
    }
    
    public void setIntroduction(String introduction) {
        if (introduction == null || introduction.trim().isEmpty()) {
            throw new IllegalArgumentException("Introduction cannot be empty");
        }
        this.introduction = introduction.trim();
    }
    
    // Helper method for validation
    public boolean isValid() {
        try {
            setStudentId(studentId);
            setName(name);
            setProgram(program);
            setEmail(email);
            setHobbies(hobbies);
            setIntroduction(introduction);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}