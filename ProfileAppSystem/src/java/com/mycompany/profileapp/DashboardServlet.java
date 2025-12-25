package com.mycompany.profileapp;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.mycompany.profileapp.model.ProfileBean;
import com.mycompany.profileapp.util.DBConnection;

public class DashboardServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<ProfileBean> profiles = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            // Get database connection
            conn = DBConnection.getConnection();
            
            // Query to get all profiles ordered by ID
            String sql = "SELECT id, student_id, name, program, email, hobbies, introduction " +
                        "FROM profiles ORDER BY id";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            
            // Process results
            while (rs.next()) {
                ProfileBean profile = new ProfileBean();
                profile.setId(rs.getInt("id"));
                profile.setStudentId(rs.getString("student_id"));
                profile.setName(rs.getString("name"));
                profile.setProgram(rs.getString("program"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setIntroduction(rs.getString("introduction"));
                
                profiles.add(profile);
            }
            
            // Set attributes for JSP
            request.setAttribute("profiles", profiles);
            request.setAttribute("profileCount", profiles.size());
            
            // Forward to dashboard JSP
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
            
        } catch (Exception e) {
            // Handle errors
            e.printStackTrace();
            request.setAttribute("errorMessage", "Error loading profiles: " + e.getMessage());
            request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
        } finally {
            // Close resources
            DBConnection.close(rs);
            DBConnection.close(pstmt);
            DBConnection.close(conn);
        }
    }
}