<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registration Status</title>
    <style>
        body {
            background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        .status-card {
            width: 500px;
            background-color: #ffffff;
            padding: 40px;
            border-radius: 15px;
            text-align: center;
            /* Default Shadow */
            box-shadow: 0 10px 25px rgba(0,0,0,0.1);
            transition: all 0.3s ease-in-out;
            border-top: 5px solid #4caf50; /* Green success bar */
        }

        /* Hover Effect with Box Shadow */
        .status-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 20px 40px rgba(0, 0, 0, 0.15);
        }

        .icon-circle {
            width: 60px;
            height: 60px;
            background-color: #e8f5e9;
            color: #4caf50;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 30px;
            margin: 0 auto 20px;
            font-weight: bold;
        }

        h3 {
            color: #2c3e50;
            margin-bottom: 30px;
            line-height: 1.5;
            font-weight: 500;
        }

        .button-group {
            display: flex;
            justify-content: center;
            gap: 15px;
        }

        .btn {
            text-decoration: none;
            padding: 12px 25px;
            border-radius: 8px;
            font-weight: bold;
            font-size: 14px;
            transition: 0.3s;
        }

        .btn-enroll {
            background-color: #4caf50;
            color: white;
        }

        .btn-enroll:hover {
            background-color: #43a047;
            box-shadow: 0 4px 12px rgba(76, 175, 80, 0.3);
        }

        .btn-view {
            background-color: #2196f3;
            color: white;
        }

        .btn-view:hover {
            background-color: #1e88e5;
            box-shadow: 0 4px 12px rgba(33, 150, 243, 0.3);
        }
    </style>
</head>
<body>

    <div class="status-card">
        <div class="icon-circle">✓</div>
        
        <!-- Displays the message passed from your controller -->
        <h3>${successMsg}</h3>

        <div class="button-group">
            <a href="/student/" class="btn btn-enroll">Enroll Again</a>
            <a href="/student/enrolled-student-info" class="btn btn-view">View Students List</a>
        </div>
    </div>
    
</body>
</html>
