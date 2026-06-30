<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.model.Student" %>

<%
if(session.getAttribute("userName")==null){
	response.sendRedirect("login.jsp");
	return;
}

Student student =
(Student)request.getAttribute("student");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Student</title>

<style>

	body{
		margin:0;
		padding:0;
		font-family:Arial, sans-serif;
		background:linear-gradient(to right, #ff9966, #ff5e62);
		height:100vh;
		display:flex;
		justify-content:center;
		align-items:center;
	}

	.container{
		background:white;
		padding:40px;
		width:380px;
		border-radius:12px;
		box-shadow:0px 0px 15px rgba(0,0,0,0.2);
	}

	h2{
		text-align:center;
		margin-bottom:25px;
		color:#333;
	}

	label{
		font-weight:bold;
		color:#444;
	}

	input[type="text"]{
		width:100%;
		padding:12px;
		margin-top:8px;
		margin-bottom:18px;
		border:1px solid #ccc;
		border-radius:6px;
		font-size:15px;
		box-sizing:border-box;
	}

	input[type="submit"]{
		width:100%;
		padding:12px;
		background:#ff5e62;
		color:white;
		border:none;
		border-radius:6px;
		font-size:16px;
		cursor:pointer;
	}

</style>

</head>

<body>

<div class="container">

	<h2>Edit Student</h2>

	<form action="update" method="get">

		<input type="hidden"
		name="id"
		value="<%= student.getId() %>">

		<label>Name:</label>

		<input type="text"
		name="name"
		value="<%= student.getName() %>">

		<label>Email:</label>

		<input type="text"
		name="email"
		value="<%= student.getEmail() %>">

		<label>Course:</label>

		<input type="text"
		name="course"
		value="<%= student.getCourse() %>">

		<input type="submit" value="Update Student">

	</form>

</div>

</body>
</html>