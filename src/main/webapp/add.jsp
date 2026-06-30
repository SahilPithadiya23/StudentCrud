<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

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
<title>Add Student</title>

<style>

	body{
		margin:0;
		padding:0;
		font-family:Arial, sans-serif;
		background:linear-gradient(to right, #43cea2, #185a9d);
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
		background:#185a9d;
		color:white;
		border:none;
		border-radius:6px;
		font-size:16px;
		cursor:pointer;
		transition:0.3s;
	}

	input[type="submit"]:hover{
		background:#0f3d6e;
	}

</style>

</head>

<body>

<div class="container">

	<h2>Add Student</h2>

	<form action="insert" method="get">

		<label>Name:</label>
		<input type="text" name="name" required>

		<label>Email:</label>
		<input type="text" name="email" required>

		<label>Course:</label>
		<input type="text" name="course" required>

		<input type="submit" value="Save Student">

	</form>

</div>

</body>
</html>