package com.mycompany.profileapp;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.mycompany.profileapp.model.ProfileBean;
import com.mycompany.profileapp.util.DBConnection;

public class ProfileServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            // Get form data from request
            String name = request.getParameter("name");
            String studentId = request.getParameter("studentId");
            String program = request.getParameter("program");
            String email = request.getParameter("email");
            String hobbies = request.getParameter("hobbies");
            String introduction = request.getParameter("introduction");
            
            // Create ProfileBean and set values
            ProfileBean profile = new ProfileBean();
            profile.setStudentId(studentId);
            profile.setName(name);
            profile.setProgram(program);
            profile.setEmail(email);
            profile.setHobbies(hobbies);
            profile.setIntroduction(introduction);
            
            // Validate the profile
            if (!profile.isValid()) {
                throw new IllegalArgumentException("Invalid profile data");
            }
            
            // Get database connection
            conn = DBConnection.getConnection();
            
            // Check if student ID already exists
            String checkSql = "SELECT id FROM profiles WHERE student_id = ?";
            pstmt = conn.prepareStatement(checkSql);
            pstmt.setString(1, studentId);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                // Student ID already exists
                request.setAttribute("errorMessage", "Student ID already exists!");
                request.getRequestDispatcher("/addProfile.html").forward(request, response);
                return;
            }
            DBConnection.close(pstmt);
            
            // Insert new profile into database
            String insertSql = "INSERT INTO profiles (student_id, name, program, email, hobbies, introduction) " +
                              "VALUES (?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, profile.getStudentId());
            pstmt.setString(2, profile.getName());
            pstmt.setString(3, profile.getProgram());
            pstmt.setString(4, profile.getEmail());
            pstmt.setString(5, profile.getHobbies());
            pstmt.setString(6, profile.getIntroduction());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                // Get the generated ID
                rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    profile.setId(rs.getInt(1));
                }
                
                // Set attributes for JSP
                request.setAttribute("name", profile.getName());
                request.setAttribute("studentId", profile.getStudentId());
                request.setAttribute("program", profile.getProgram());
                request.setAttribute("email", profile.getEmail());
                request.setAttribute("hobbies", profile.getHobbies());
                request.setAttribute("introduction", profile.getIntroduction());
                request.setAttribute("successMessage", "Profile created successfully!");
                
                // Forward to display.jsp
                RequestDispatcher dispatcher = request.getRequestDispatcher("/display.jsp");
                dispatcher.forward(request, response);
            } else {
                throw new SQLException("Failed to insert profile");
            }
            
        } catch (IllegalArgumentException e) {
            // Validation error
            request.setAttribute("errorMessage", "Validation error: " + e.getMessage());
            request.getRequestDispatcher("/addProfile.html").forward(request, response);
        } catch (SQLException e) {
            // Database error
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            request.getRequestDispatcher("/addProfile.html").forward(request, response);
        } catch (Exception e) {
            // Other errors
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error: " + e.getMessage());
            request.getRequestDispatcher("/addProfile.html").forward(request, response);
        } finally {
            // Close resources
            DBConnection.close(rs);
            DBConnection.close(pstmt);
            DBConnection.close(conn);
        }
    }
}