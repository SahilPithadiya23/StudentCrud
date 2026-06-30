<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.model.Student" %>

<%
if(session.getAttribute("userName")==null){
	response.sendRedirect("login.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student List</title>

<style>

body{
    font-family: Arial, sans-serif;
    background-color: #f4f6f9;
    margin: 0;
    padding: 20px;
}

h2{
    text-align: center;
    color: #333;
}

a{
    text-decoration: none;
}

.add-btn{
    background-color: #28a745;
    color: white;
    padding: 10px 15px;
    border-radius: 5px;
    font-weight: bold;
}

.add-btn:hover{
    background-color: #218838;
}

.logout-btn{
    background-color: #dc3545;
    color: white;
    padding: 10px 15px;
    border-radius: 5px;
    font-weight: bold;
    margin-left: 10px;
}

.logout-btn:hover{
    background-color: #c82333;
}

table{
    width: 100%;
    border-collapse: collapse;
    margin-top: 20px;
    background-color: white;
    box-shadow: 0 0 10px rgba(0,0,0,0.1);
}

table th{
    background-color: #007bff;
    color: white;
    padding: 12px;
}

table td{
    padding: 12px;
    text-align: center;
}

table tr:nth-child(even){
    background-color: #f2f2f2;
}

table tr:hover{
    background-color: #ddd;
}

.edit-btn{
    background-color: #ffc107;
    color: black;
    padding: 6px 12px;
    border-radius: 4px;
    margin-right: 5px;
}

.edit-btn:hover{
    background-color: #e0a800;
}

.delete-btn{
    background-color: #dc3545;
    color: white;
    padding: 6px 12px;
    border-radius: 4px;
}

.delete-btn:hover{
    background-color: #c82333;
}

.container{
    width: 90%;
    margin: auto;
}

.top-buttons{
	display:flex;
	justify-content:center;
	margin-top:20px;
}

</style>
</head>
<body>
<div class="container">

	<h2>Student Management System</h2>

	<div class="top-buttons">

		<a href="new" class="add-btn">
			Add Student
		</a>
		<a href="logout2" class="logout-btn">
			Logout
		</a>

	</div>

	<table border="1">
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Course</th>
			<th>Actions</th>
		</tr>
		<%
		List<Student> listStudent =
		(List<Student>)request.getAttribute("listStudent");
		for(Student student : listStudent){
		%>

		<tr>

			<td><%= student.getId() %></td>

			<td><%= student.getName() %></td>

			<td><%= student.getEmail() %></td>

			<td><%= student.getCourse() %></td>

			<td>

				<a href="edit?id=<%= student.getId() %>"
				class="edit-btn">
				Edit
				</a>

				<a href="delete?id=<%= student.getId() %>"
				class="delete-btn"
				onclick="return confirm('Are you sure to delete?')">
				Delete
				</a>

			</td>

		</tr>

		<%
		}
		%>

	</table>

</div>

</body>
</html>