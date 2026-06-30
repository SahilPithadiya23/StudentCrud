<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<style>

	body{
		margin:0;
		padding:0;
		font-family:Arial, sans-serif;
		background:linear-gradient(to right, #4facfe, #00f2fe);
		height:100vh;
		display:flex;
		justify-content:center;
		align-items:center;
	}
	
	.login-box{
		background:white;
		padding:40px;
		width:350px;
		border-radius:12px;
		box-shadow:0px 0px 15px rgba(0,0,0,0.2);
		text-align:center;
	}
	
	h2{
		margin-bottom:25px;
		color:#333;
	}
	
	input[type="text"],
	input[type="password"]{
		width:100%;
		padding:12px;
		margin-top:8px;
		margin-bottom:18px;
		border:1px solid #ccc;
		border-radius:6px;
		font-size:15px;
	}
	
	input[type="submit"]{
		width:100%;
		padding:12px;
		background:#4facfe;
		border:none;
		color:white;
		font-size:16px;
		border-radius:6px;
		cursor:pointer;
		transition:0.3s;
	}
	
	input[type="submit"]:hover{
		background:#007bff;
	}
	
	.error{
		color:red;
		margin-bottom:15px;
		font-size:14px;
	}

</style>

</head>

<body>

<div class="login-box">

	<h2>Login Page</h2>

	<%
		String error=request.getParameter("error");
		if(error!=null){
	%>

	<p class="error">
		Invalid email or password
	</p>

	<%
		}
	%>

	<form action="login2" method="post">

		<input type="text" name="email" placeholder="Enter Email">

		<input type="password" name="pass" placeholder="Enter Password">

		<input type="submit" value="Login">

	</form>

</div>

</body>
</html>