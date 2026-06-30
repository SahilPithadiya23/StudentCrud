//package com.dao;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//
//import org.hibernate.Session;
//import org.hibernate.query.Query;
//
//import com.model.Student;
////import com.mysql.cj.Query;
//
//public class LoginDao {
////	private String jdbcUrl="jdbc:mysql://localhost:3306/YOUR_DB";
////	private String name="USER_NAME";
////	private String pass="PASSWORD";
////	public boolean validate(String email,String password) {
////		boolean status=false;
////		try {
////			Class.forName("com.mysql.cj.jdbc.Driver");
////			Connection con=DriverManager.getConnection(jdbcUrl, name, pass);
////			PreparedStatement ps=con.prepareStatement("Select * from user where email=? and password=?");
////			ps.setString(1, email);
////			ps.setString(2, password);
////			ResultSet rs=ps.executeQuery();
////			status=rs.next();
////		}
////		catch(Exception e) {
////			System.out.println(e);
////		}
////		return status;
////	}
//	
//	
//	public boolean check(String email,String pass) {
//		boolean status=false;
//		Session session=Hibernate_util.getSessionFactory().openSession();
//		try {
//			String hql="From user where email=:email AND Password=:pass";
//			Query<Student> query=session.createQuery(hql, Student.class);
//			query.setParameter("email", email);
//	        query.setParameter("pass", pass);
//	        
//	        Student std = query.uniqueResult();
//
//            if (std != null) {
//                status = true;
//            }
//		}catch(Exception e) {
//			throw new IllegalArgumentException(e.getMessage());
//			
//		}
//		finally {
//			session.close();
//		}
//		return status;
//	}
//}	

package com.dao;

import org.hibernate.Session;
import org.hibernate.query.Query;

import com.model.User;

public class LoginDao {

    public boolean check(String email,String pass) {

        boolean status=false;

        Session session=Hibernate_util
                .getSessionFactory()
                .openSession();

        try {

            String hql="FROM User WHERE email=:email AND pass=:pass";

            Query<User> query=session.createQuery(hql,User.class);

            query.setParameter("email", email);
            query.setParameter("pass", pass);

            User u=query.uniqueResult();

            if(u!=null) {
                status=true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
        finally {
            session.close();
        }

        return status;
    }
}