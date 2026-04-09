<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Student Enrollment Form</title>
    <style>
        body {
            background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }

        #form-container {
            width: 450px;
            background-color: whitesmoke;
            padding: 30px;
            border-radius: 15px;
            /* Default subtle shadow */
            box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
            transition: all 0.3s ease;
            border: 1px solid rgba(0,0,0,0.05);
        }

        /* Enhanced Box Shadow on Hover */
        #form-container:hover {
            transform: translateY(-5px);
            box-shadow: 0 15px 30px rgba(0, 0, 0, 0.2);
        }

        h2 {
            color: #2c3e50;
            text-align: center;
            margin-bottom: 25px;
            font-size: 1.5rem;
        }

        table { width: 100%; }
        td { padding: 10px 5px; color: #444; }

        /* Input Styling */
        input[type="text"], input[type="email"], select {
            width: 100%;
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 5px;
            box-sizing: border-box;
        }
		select option:focus {
			
			outline: none;
			           border-color: #00aaff;
			           box-shadow: 0 0 5px rgba(52, 152, 219, 0.3);

		}

        input:focus {
            outline: none;
            border-color: #00aaff;
            box-shadow: 0 0 5px rgba(52, 152, 219, 0.3);
        }

        /* Button Styling */
        .btn-container {
            display: flex;
            gap: 10px;
            margin-top: 20px;
        }

        button {
            flex: 1;
            padding: 10px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-weight: bold;
            transition: background 0.3s;
        }

        .btn-register {
            background-color: #3498db;
            color: white;
        }

        .btn-register:hover {
            background-color: #2980b9;
        }

        .btn-clear {
            background-color: #95a5a6;
            color: white;
        }

        .btn-clear:hover {
            background-color: #7f8c8d;
        }

        .view-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            text-decoration: none;
            color: #3498db;
            font-size: 0.9rem;
        }
        
        .view-link:hover { text-decoration: underline; }
    </style>
    
    <script>
        function confirmReset() {
            return confirm("Are you sure you want to reset the form? All data will be lost.");
        }
    </script>
</head>
<body>

<div id="form-container">
    <h2>Course Enrollment</h2>
    
    <form:form action="enroll/" method="post" modelAttribute="student">
        <table>
            <tr>
                <td>Name:</td>
                <td><form:input path="sname" placeholder="Enter Your Name" required="true" /></td>
            </tr>
            <tr>
                <td>Email Id:</td>
                <td><form:input type="email" path="email" placeholder="Enter Your Mail Id" required="true"/></td>
            </tr>
            <tr>
                <td>Gender:</td>
                <td>
                    <form:radiobutton path="gender" value="Male" /> Male
                    <form:radiobutton path="gender" value="Female" /> Female
                </td>
            </tr>
            <tr>
                <td>Course:</td>
                <td>
                    <form:select path="course" required="true">
                        <form:option value="">--Select Course--</form:option>
                        <form:options items="${courses}"/>
                    </form:select>
                </td>
            </tr>
            <tr>
                <td style="vertical-align: top;">Timings:</td>
                <td>
                    <form:checkboxes path="timings" items="${timings}" delimiter="<br/>"/>
                </td>
            </tr>
        </table>

        <div class="btn-container">
            <button type="submit" class="btn-register">Register Now</button>
            <button type="reset" class="btn-clear" onclick="return confirmReset()">Clear Form</button>
        </div>
    </form:form>

    <a href="/student/enrolled-student-info" class="view-link">View Enrolled Students</a>
</div>

</body>
</html>
