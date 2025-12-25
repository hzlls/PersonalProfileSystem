<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Student Profile - CSC584</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        .edit-header {
            background: linear-gradient(135deg, #3C0008 100%);
            color: white;
            padding: 30px;
            text-align: center;
            border-radius: 15px 15px 0 0;
        }
        
        .edit-header h1 {
            font-size: 2.2em;
            margin-bottom: 10px;
        }
        
        .back-link {
            display: inline-block;
            margin-top: 20px;
            color: white;
            text-decoration: none;
            font-weight: bold;
        }
        
        .back-link:hover {
            text-decoration: underline;
        }
        
        .error-message {
            background-color: #f8d7da;
            color: #721c24;
            padding: 15px;
            margin: 20px;
            border-radius: 8px;
            border: 1px solid #f5c6cb;
        }
        
        .form-note {
            color: #666;
            font-size: 0.9em;
            margin-top: 5px;
        }
    </style>
</head>
<body>
    <div class="container">
        <div class="edit-header">
            <h1>Edit Profile</h1>
            <p>Update the profile information</p>
            <a href="dashboard" class="back-link">← Back to Dashboard</a>
        </div>
        
        <!-- Display Error Messages -->
        <c:if test="${not empty errorMessage}">
            <div class="error-message">
                ${errorMessage}
            </div>
        </c:if>
        
        <form action="editProfile" method="POST" class="profile-form">
            <!-- Hidden field for profile ID -->
            <input type="hidden" name="id" value="${profile.id}">
            
            <div class="form-group">
                <label for="studentId">Student ID:</label>
                <input type="text" id="studentId" name="studentId" 
                       value="${profile.studentId}" required 
                       placeholder="Enter your student ID">
                <div class="form-note">Cannot be changed to an existing student ID</div>
            </div>
            
            <div class="form-group">
                <label for="name">Name:</label>
                <input type="text" id="name" name="name" 
                       value="${profile.name}" required 
                       placeholder="Enter your full name">
            </div>
            
            <div class="form-group">
                <label for="program">Program:</label>
                <input type="text" id="program" name="program" 
                       value="${profile.program}" required 
                       placeholder="Enter your program (e.g., Computer Science)">
            </div>
            
            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email" 
                       value="${profile.email}" required 
                       placeholder="Enter your email address">
            </div>
            
            <div class="form-group">
                <label for="hobbies">Hobbies:</label>
                <input type="text" id="hobbies" name="hobbies" 
                       value="${profile.hobbies}" required 
                       placeholder="e.g., Reading, Gaming, Sports">
            </div>
            
            <div class="form-group">
                <label for="introduction">Self Introduction:</label>
                <textarea id="introduction" name="introduction" rows="5" required 
                          placeholder="Tell us about yourself...">${profile.introduction}</textarea>
            </div>
            
            <div class="form-group">
                <button type="submit" class="submit-btn" style="background: linear-gradient(135deg, #4CAF50 100%);">
                    Update Profile
                </button>
        </form>
    </div>
</body>
</html>