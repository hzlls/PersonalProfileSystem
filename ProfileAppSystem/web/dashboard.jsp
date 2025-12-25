<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Profiles Dashboard - CSC584</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        /* Dashboard specific styles that match your design */
        .dashboard-container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 20px;
        }
        
        .dashboard-header {
            text-align: center;
            margin-bottom: 40px;
        }
        
        .dashboard-header h1 {
            font-size: 2.5em;
            color: #3C0008;
            margin-bottom: 10px;
        }
        
        .dashboard-header p {
            font-size: 1.2em;
            color: #666;
        }
        
        .action-buttons {
            text-align: center;
            margin: 30px 0;
        }
        
        .add-btn {
            display: inline-block;
            background: linear-gradient(135deg, #3C0008 100%);
            color: white;
            padding: 12px 30px;
            text-decoration: none;
            border-radius: 8px;
            font-weight: bold;
            font-size: 1.1em;
            transition: transform 0.2s;
        }
        
        .add-btn:hover {
            transform: translateY(-2px);
        }
        
        /* Messages */
        .message {
            padding: 15px;
            margin: 20px 0;
            border-radius: 8px;
            text-align: center;
            font-weight: bold;
        }
        
        .success-message {
            background-color: #d4edda;
            color: #155724;
            border: 1px solid #c3e6cb;
        }
        
        .error-message {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        
        /* Table Styles */
        .table-container {
            background: white;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
            overflow: hidden;
            margin-top: 20px;
        }
        
        .table-header {
            background: linear-gradient(135deg, #3C0008 100%);
            color: white;
            padding: 25px 30px;
        }
        
        .table-header h2 {
            font-size: 1.8em;
            margin: 0;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
        }
        
        th {
            background-color: #f8f9fa;
            padding: 18px 20px;
            text-align: left;
            font-weight: bold;
            color: #333;
            border-bottom: 2px solid #e9ecef;
            font-size: 1.1em;
        }
        
        td {
            padding: 18px 20px;
            border-bottom: 1px solid #e9ecef;
            color: #555;
        }
        
        tr:hover {
            background-color: #f8f9fa;
        }
        
        /* Action buttons in table */
        .action-cell {
            display: flex;
            gap: 10px;
        }
        
        .table-btn {
            padding: 8px 16px;
            border: none;
            border-radius: 6px;
            font-weight: bold;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
            text-align: center;
            font-size: 0.9em;
            transition: all 0.2s;
        }
        
        .edit-btn {
            background: #4CAF50;
            color: white;
        }
        
        .edit-btn:hover {
            background: #45a049;
            transform: translateY(-1px);
        }
        
        .delete-btn {
            background: #f44336;
            color: white;
        }
        
        .delete-btn:hover {
            background: #da190b;
            transform: translateY(-1px);
        }
        
        /* No data message */
        .no-data {
            text-align: center;
            padding: 60px 20px;
            color: #777;
            font-size: 1.1em;
        }
        
        .no-data h3 {
            color: #3C0008;
            margin-bottom: 10px;
        }
        
        /* Stats info */
        .stats-info {
            background: #f8f9fa;
            padding: 15px 25px;
            border-radius: 10px;
            margin-bottom: 20px;
            border-left: 4px solid #3C0008;
        }
        
        .stats-info p {
            margin: 5px 0;
            color: #555;
        }
        
        /* Database status indicators */
        .status-indicator {
            display: inline-block;
            width: 10px;
            height: 10px;
            border-radius: 50%;
            margin-right: 8px;
        }
        
        .status-connected {
            background-color: #4CAF50;
        }
        
        .status-disconnected {
            background-color: #f44336;
        }
    </style>
</head>
<body>
    <div class="dashboard-container">
        <!-- Header -->
        <div class="dashboard-header">
            <h1>Student Profile Management System</h1>
            <p>View and manage all student profiles in the system</p>
        </div>
        
        <!-- Display Messages -->
        <c:if test="${not empty param.message}">
            <div class="message success-message">
                ${param.message}
            </div>
        </c:if>
        
        <c:if test="${not empty param.error}">
            <div class="message error-message">
                ${param.error}
            </div>
        </c:if>
        
        <!-- Action Buttons -->
        <div class="action-buttons">
            <a href="addProfile.html" class="add-btn">Add New Student Profile</a>
        </div>
        
        <!-- Table Container -->
        <div class="table-container">
            <div class="table-header">
                <h2>All Student Profiles</h2>
            </div>
            
            <!-- Check if there are profiles -->
            <c:choose>
                <c:when test="${not empty profiles and profileCount > 0}">
                    <!-- Table with Data -->
                    <table>
                        <thead>
                            <tr>
                                <th>No.</th>
                                <th>Student ID</th>
                                <th>Name</th>
                                <th>Program</th>
                                <th>Email</th>
                                <th>Hobbies</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <!-- Loop through profiles using JSTL -->
                            <c:forEach var="profile" items="${profiles}" varStatus="loop">
                                <tr>
                                    <td>${loop.index + 1}</td>
                                    <td>${profile.studentId}</td>
                                    <td>${profile.name}</td>
                                    <td>${profile.program}</td>
                                    <td>${profile.email}</td>
                                    <td>${profile.hobbies}</td>
                                    <td class="action-cell">
                                        <!-- Edit Button -->
                                        <a href="editProfile?id=${profile.id}" class="table-btn edit-btn">Edit</a>
                                        
                                        <!-- Delete Button with JavaScript Confirmation -->
                                        <a href="#" onclick="confirmDelete(${profile.id}, '${profile.name}')" 
                                           class="table-btn delete-btn">Delete</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <!-- No data message -->
                    <div class="no-data">
                        <h3>No Student Profiles Found in Database</h3>
                        <p>The table is currently empty. Student profiles will appear here after:</p>
                        <ol style="text-align: left; max-width: 500px; margin: 20px auto;">
                            <li>You create your first profile using the form</li>
                            <li>The database connection is properly configured</li>
                            <li>You submit profiles using the "Add New Student Profile" button</li>
                        </ol>
                        <p>Click "Add New Student Profile" to create your first profile.</p>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
        
        <!-- Footer Note -->
        <div style="text-align: center; margin-top: 30px; color: #777; font-size: 0.9em;">
            <p>Profile Management System with Database | Total Profiles: ${profileCount}</p>
        </div>
    </div>
    
    <script>
        // JavaScript for delete confirmation
        function confirmDelete(id, name) {
            if (confirm('Are you sure you want to delete profile: ' + name + '?\n\nThis action cannot be undone.')) {
                window.location.href = 'deleteProfile?id=' + id;
            }
        }
        
        // Simple JavaScript for future use
        document.addEventListener('DOMContentLoaded', function() {
            console.log('Dashboard loaded. Total profiles: ${profileCount}');
            
            // Show database status
            const statusIndicator = document.querySelector('.status-indicator');
            if (${profileCount} >= 0) {
                statusIndicator.className = 'status-indicator status-connected';
                statusIndicator.title = 'Database Connected';
            } else {
                statusIndicator.className = 'status-indicator status-disconnected';
                statusIndicator.title = 'Database Disconnected';
            }
        });
    </script>
</body>
</html>