<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Welcome Page</title>
<style>
	body{
		font-family: Arial;
		text-align:center;
		margin-top:100px;
		background-color:#f2f2f2;
	}
	.container{
		background:white;
		padding:40px;
		width:400px;
		margin:auto;
		border-radius:10px;
		box-shadow:0px 0px 10px gray;
	}
	
	a{
		text-decoration:none;
	}
	
	button{
		padding:10px 20px;
		font-size:16px;
		background-color:blue;
		color:white;
		border:none;
		border-radius:5px;
		cursor:pointer;
	}
	
	button:hover{
		background-color:darkblue;
	}
</style>

</head>
<body>

<div class="container">

	<h1>Welcome to CrudOperations Project</h1>
	
	<p>Servlet + JSP + JDBC Login System</p>
	
	<a href="login.jsp">
		<button>Go To Login Page</button>
	</a>

</div>

</body>
</html>