package com.servlet;

import java.io.IOException;
import java.util.List;

import javax.security.auth.message.callback.PrivateKeyCallback.Request;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.StudentDao;
import com.model.Student;

@WebServlet("/")
public class StudentServlet extends HttpServlet {
	private StudentDao studentDao;
	public void init() {
		studentDao=new StudentDao();
		
	}
	protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException {
		String action=request.getServletPath();
		try {
			switch(action) {
			case "/new":
				showNewForm(request,response);
				break;
			case "/insert":
				insertStudent(request,response);
				break;
			case "/delete":
				deleteStudent(request,response);
				break;
			case "/edit":
				showEditForm(request, response);
				break;

			case "/update":
				updateStudent(request, response);
				break;

			case "/list":
				listStudent(request, response);
				break;

			default:
				response.sendRedirect("login.jsp");
				break;	
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		//list
	}
		private void listStudent(HttpServletRequest request,HttpServletResponse response) throws Exception {
			List<Student> listStudent=studentDao.selectAllStudents();
			request.setAttribute("listStudent", listStudent);
			RequestDispatcher dispatcher=request.getRequestDispatcher("list.jsp");
			dispatcher.forward(request, response);
		}
		//insert
		private void insertStudent(HttpServletRequest request,HttpServletResponse response) throws Exception{
			String name=request.getParameter("name");
			String email=request.getParameter("email");
			String course=request.getParameter("course");
			Student newStudent=new Student(name,email,course);
			studentDao.insertStudent(newStudent);
			response.sendRedirect("list");
		}
		//delete
		private void deleteStudent(HttpServletRequest request,HttpServletResponse response) throws Exception{
			Long id=(long) Integer.parseInt(request.getParameter("id"));
			studentDao.deleteStudent(id);
			response.sendRedirect("list");
		}
		//show edit
		private void showEditForm(HttpServletRequest request,HttpServletResponse response) throws Exception{
			Long id=(long) Integer.parseInt(request.getParameter("id"));
			Student existingStudent=studentDao.selectStudent(id);
			request.setAttribute("student", existingStudent);
			RequestDispatcher dispatcher=request.getRequestDispatcher("edit.jsp");
			dispatcher.forward(request, response);
			
		}
		
		//update
		private void updateStudent(HttpServletRequest request,HttpServletResponse response) throws Exception{
			Long id=(long) Integer.parseInt(request.getParameter("id"));
			String name=request.getParameter("name");
			String email=request.getParameter("email");
			String course=request.getParameter("course");
			
			Student book=new Student(id,name,email,course);
			studentDao.updateStudent(book);
			response.sendRedirect("list");
		}
		private void showNewForm(HttpServletRequest request,HttpServletResponse response) throws Exception{
			RequestDispatcher dispatcher=request.getRequestDispatcher("add.jsp");
			dispatcher.forward(request, response);
		}
	
}
