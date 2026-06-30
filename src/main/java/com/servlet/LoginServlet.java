package com.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.dao.LoginDao;

@WebServlet("/login2")
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
		String userName=request.getParameter("email");
		String password=request.getParameter("pass");
		LoginDao Dao=new LoginDao();
		if(Dao.check(userName, password)) {
			HttpSession session=request.getSession();
			session.setAttribute("userName", userName);
			response.sendRedirect("list");
			
		}else {
			response.sendRedirect("login.jsp?error=1");
		}
	}
}
