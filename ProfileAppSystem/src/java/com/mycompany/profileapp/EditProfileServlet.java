package com.mycompany.profileapp;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.mycompany.profileapp.model.ProfileBean;
import com.mycompany.profileapp.util.DBConnection;

public class EditProfileServlet extends HttpServlet {
    
    // Handle GET request (load profile for editing)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            response.sendRedirect("dashboard");
            return;
        }
        
        int id = Integer.parseInt(idParam);
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = DBConnection.getConnection();
            String sql = "SELECT id, student_id, name, program, email, hobbies, introduction " +
                        "FROM profiles WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                ProfileBean profile = new ProfileBean();
                profile.setId(rs.getInt("id"));
                profile.setStudentId(rs.getString("student_id"));
                profile.setName(rs.getString("name"));
                profile.setProgram(rs.getString("program"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setIntroduction(rs.getString("introduction"));
                
                request.setAttribute("profile", profile);
                request.getRequestDispatcher("/editProfile.jsp").forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Profile not found!");
                request.getRequestDispatcher("/dashboard").forward(request, response);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error loading profile: " + e.getMessage());
            request.getRequestDispatcher("/dashboard").forward(request, response);
        } finally {
            DBConnection.close(rs);
            DBConnection.close(pstmt);
            DBConnection.close(conn);
        }
    }
    
    // Handle POST request (update profile)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idParam = request.getParameter("id");
        if (idParam == null || idParam.trim().isEmpty()) {
            response.sendRedirect("dashboard");
            return;
        }
        
        int id = Integer.parseInt(idParam);
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            // Get form data
            String name = request.getParameter("name");
            String studentId = request.getParameter("studentId");
            String program = request.getParameter("program");
            String email = request.getParameter("email");
            String hobbies = request.getParameter("hobbies");
            String introduction = request.getParameter("introduction");
            
            // Validate data
            ProfileBean profile = new ProfileBean();
            profile.setId(id);
            profile.setStudentId(studentId);
            profile.setName(name);
            profile.setProgram(program);
            profile.setEmail(email);
            profile.setHobbies(hobbies);
            profile.setIntroduction(introduction);
            
            if (!profile.isValid()) {
                throw new IllegalArgumentException("Invalid profile data");
            }
            
            // Update database
            conn = DBConnection.getConnection();
            
            // Check if student ID conflicts with other profiles
            String checkSql = "SELECT id FROM profiles WHERE student_id = ? AND id != ?";
            pstmt = conn.prepareStatement(checkSql);
            pstmt.setString(1, studentId);
            pstmt.setInt(2, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                request.setAttribute("errorMessage", "Student ID already exists for another profile!");
                request.setAttribute("profile", profile);
                request.getRequestDispatcher("/editProfile.jsp").forward(request, response);
                return;
            }
            DBConnection.close(pstmt);
            
            // Update profile
            String updateSql = "UPDATE profiles SET student_id = ?, name = ?, program = ?, " +
                              "email = ?, hobbies = ?, introduction = ? WHERE id = ?";
            pstmt = conn.prepareStatement(updateSql);
            pstmt.setString(1, profile.getStudentId());
            pstmt.setString(2, profile.getName());
            pstmt.setString(3, profile.getProgram());
            pstmt.setString(4, profile.getEmail());
            pstmt.setString(5, profile.getHobbies());
            pstmt.setString(6, profile.getIntroduction());
            pstmt.setInt(7, profile.getId());
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                response.sendRedirect("dashboard?message=Profile updated successfully!");
            } else {
                throw new SQLException("Failed to update profile");
            }
            
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", "Validation error: " + e.getMessage());
            request.getRequestDispatcher("/editProfile.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
            request.getRequestDispatcher("/editProfile.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error: " + e.getMessage());
            request.getRequestDispatcher("/editProfile.jsp").forward(request, response);
        } finally {
            DBConnection.close(pstmt);
            DBConnection.close(conn);
        }
    }
}