package com.dao;

import java.beans.Expression;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.model.Student;


public class StudentDao {
//	private String jdbcURL="jdbc:mysql://localhost:3306/YOUR_DATABASE";
//	private String jdbcUsername="YOUR_USERNAME";
//	private String jdbcPassword="YOUR_PASSWORD";
//	private static final String INSERT_STUDENT_SQL="insert into student(name,email,course) values(?,?,?)";
//	private static final String SELECT_ALL_STUDENT="select * from student";
//	private static final String DELETE_STUDENT_SQL="delete from student where id=?";
//	private static final String SELECT_STUDENT_BY_ID="select * from student where id=?";
//	private static final String UPDATE_STUDENT_SQL="update student set name=?,email=?,course=? where id=?";
//	protected Connection getConnection() {
//		Connection connection=null;
//		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			connection = DriverManager.getConnection(
//					jdbcURL,
//					jdbcUsername,
//					jdbcPassword);
//		}catch(Exception e){
//			e.printStackTrace();
//		}
//		return connection;
//	}
//	//insert
//	public void insertStudent(Student student) {
//		try(Connection connection=getConnection();
//				PreparedStatement preparedStatement=connection.prepareStatement(INSERT_STUDENT_SQL)) {
//			preparedStatement.setString(1, student.getName());
//			preparedStatement.setString(2, student.getEmail());
//			preparedStatement.setString(3, student.getCourse());
//			preparedStatement.executeUpdate();
//		}catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//	//select all student
//	public List<Student> selectAllStudents(){
//		List<Student> students=new ArrayList<>();
//		try(Connection connection=getConnection();
//				PreparedStatement preparedStatement=connection.prepareStatement(SELECT_ALL_STUDENT)){
//			
//			ResultSet rs=preparedStatement.executeQuery();
//			while(rs.next()) {
//				int id=rs.getInt("id");
//				String name=rs.getString("name");
//				String email=rs.getString("email");
//				String course=rs.getString("course");
//				students.add(new Student(id,name,email,course));
//			}
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//		return students;
//	}
//	
//	//delete
//	public boolean deleteStudent(int id) {
//		boolean rowDeleted=false;
//		try(Connection connection=getConnection();
//				PreparedStatement statement=connection.prepareStatement(DELETE_STUDENT_SQL)){
//			statement.setInt(1, id);
//			rowDeleted=statement.executeUpdate()>0;
//			
//		}catch(Exception e) {
//			e.printStackTrace(s);
//		}
//		return rowDeleted;
//	}
//	
//	//select by id
//	public Student selectStudent(int id) {
//		Student student=null;
//		try(Connection connection=getConnection();
//				PreparedStatement preparedStatement=connection.prepareStatement(SELECT_STUDENT_BY_ID)){
//			
//			preparedStatement.setInt(1, id);
//			ResultSet rs=preparedStatement.executeQuery();
//			while(rs.next()) {
//				String name=rs.getString("name");
//				String email=rs.getString("email");
//				String course=rs.getString("course");
//				student=new Student(id,name,email,course);
//				
//			}
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//		return student;
//	}
//	
//	//update
//	public boolean updateStudent(Student student) {
//		boolean rowUpdated=false;
//		try(Connection connection=getConnection();
//				PreparedStatement statement=connection.prepareStatement(UPDATE_STUDENT_SQL)
//				){
//			statement.setString(1, student.getName());
//			statement.setString(2, student.getEmail());
//			statement.setString(3, student.getCourse());
//			statement.setInt(4, student.getId());
//			rowUpdated = statement.executeUpdate() > 0;
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//		return rowUpdated;
//	}
	
	
	
	
	//insert
	public void insertStudent(Student student) {
		Session session=Hibernate_util.getSessionFactory().openSession();
		Transaction ts=null;
		try {
			ts=session.beginTransaction();
			session.save(student);
			ts.commit();
			System.out.println("Entered successfully");
	
		}catch(Exception e) {
			if(ts!=null) {
				ts.rollback();
			}
			throw new IllegalArgumentException(e.getMessage());
		}
		finally {
			session.close();
		}
	}
	
	//select all student
	
	public List<Student> selectAllStudents(){
		Session session=Hibernate_util.getSessionFactory().openSession();
		try {
			
			return session.createQuery("From Student", Student.class).getResultList();
		}catch(Exception e) {
			throw new IllegalArgumentException(e.getMessage());
		}finally {
			session.close();
		}
	}
	
	//delete
	
	public boolean deleteStudent(Long id) {
		Session session=Hibernate_util.getSessionFactory().openSession();
		Transaction ts=null;
		boolean status=false;
		try {
			ts=session.beginTransaction();
			Student std=session.get(Student.class, id);
			if(std!=null) {
				session.delete(std);
				status=true;
			}
			ts.commit();
			
		}catch(Exception e) {
			if(ts!=null) {
				ts.rollback();
			}
			throw new IllegalArgumentException(e.getMessage());
		}finally {
			session.close();
		}
		return status;
	}
	
	
	//select by id
	
	public Student selectStudent(Long id) {
		Session session=Hibernate_util.getSessionFactory().openSession();
		try {
			Student std=session.get(Student.class, id);
			return std;
			
		}catch(Exception e) {
			throw new IllegalArgumentException(e.getMessage());
		}finally {
			session.close();
		}
	}
	
	
	//update
	
	public void updateStudent(Student student) {
		Session session=Hibernate_util.getSessionFactory().openSession();
		Transaction ts=null;
		try {
			ts=session.beginTransaction();
			session.update(student);
			ts.commit();
		}catch(Exception e) {
			if(ts!=null) {
				ts.rollback();
			}
			throw new IllegalArgumentException(e.getMessage());
		}
		finally{
			session.close();
		}
	}
}
