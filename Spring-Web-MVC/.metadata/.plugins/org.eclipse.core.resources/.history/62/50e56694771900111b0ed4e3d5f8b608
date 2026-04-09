<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!doctype html>
<html lang="en">
  <head>
    <meta charset="ISO-8859-1" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Student Enrollment Information</title>
    <style>
      body {
        background-color: whitesmoke;
        font-family: Arial, sans-serif;
      }
      .outer {
        width: 70%;
        background-color: rgb(214, 213, 211);
        margin: 50px auto;
        padding: 20px;
        border-radius: 10px;
        box-shadow: 2px 2px 10px #ccc;
      }
      .outer a {
        text-decoration: none;
        display: block;
        text-align: right;
        margin-bottom: 10px;
        color: #4caf50;
        font-weight: bold;
      }
      .inner {
        background-color: azure;
        border-radius: 20px;
        padding: 15px;
		
      }
      table {
        border-collapse: collapse;
      <!-- width: 500px;-->
        background: white;
      }
      th,td {
        border: 1px solid #ddd;
        text-align: left;
        padding: 12px;
      }
      th {
        background-color: #4caf50;
        color: white;
      }
      tr:nth-child(even) {
        background-color: #f9f9f9;
      }
      tr:nth-child(odd) {
        background-color: #e1dfdf;
      }
      tr:hover {
        background-color: #9059ef;
		color:white;
      }
	  #edit:hover {
	    background-color: #9059ef;
	 	color:white;
	  }
    </style>
  </head>
  <body>
    <div class="outer">
      <a href="/student/enroll">+ Enroll Student</a>
      <div class="inner">
        <h3>Student's Enrollment Data</h3>
        <table rules="groups">
          <thead>
            <tr>
              <th>S.No</th>
              <th>Name</th>
              <th>Email</th>
              <th>Gender</th>
              <th>Course</th>
              <th>Timings</th>
			  <th>ops</th>
            </tr>
          </thead>
          <tbody>
            <c:forEach items="${studentsData}" var="student" varStatus="index">
              <tr>
                <td>${index.count}</td>
                <td><c:out value="${student.sname}" /> </td>
                <td><c:out value="${student.email}" /></td>
                <td><c:out value="${student.gender}" /></td>
                <td><c:out value="${student.course}" /></td>
                <td><c:out value="${student.timings}" /></td>
				<td><a id="edit" href="student/updateForm?sno=${index.count}" >Edit</a></td>
              </tr>
            </c:forEach>
            <c:if test="${empty studentsData}">
              <tr>
                <td colspan="6" style="text-align: center">
                  No enrollment data found.
                </td>
              </tr>
            </c:if>
          </tbody>
        </table>
      </div>
    </div>
  </body>
</html>
