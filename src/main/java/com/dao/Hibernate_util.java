package com.dao;



import org.hibernate.SessionFactory;
import org.hibernate.boot.model.naming.IllegalIdentifierException;
import org.hibernate.cfg.Configuration;



public class Hibernate_util {
	private static final SessionFactory sessionfactory;
	static {
		try {
			Configuration config=new Configuration();
			config.configure("hibernate.cfg.xml");
			sessionfactory=config.buildSessionFactory();
		}catch(Exception e) {
			System.out.println("Sesstion factory not created");

            e.printStackTrace();

            throw new ExceptionInInitializerError(e);
		}
	}
	public static SessionFactory getSessionFactory() {
		return sessionfactory;
	}
	public static void shutdown() {
		getSessionFactory().close();
	}
}
