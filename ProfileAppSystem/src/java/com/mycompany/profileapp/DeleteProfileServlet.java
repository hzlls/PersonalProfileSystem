package com.mycompany.profileapp;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import com.mycompany.profileapp.util.DBConnection;

public class DeleteProfileServlet extends HttpServlet {
    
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
        
        try {
            conn = DBConnection.getConnection();
            String sql = "DELETE FROM profiles WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                response.sendRedirect("dashboard?message=Profile deleted successfully!");
            } else {
                response.sendRedirect("dashboard?error=Profile not found!");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            response.sendRedirect("dashboard?error=Database error: " + e.getMessage());
        } finally {
            DBConnection.close(pstmt);
            DBConnection.close(conn);
        }
    }
}