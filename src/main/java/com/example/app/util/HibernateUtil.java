package com.example.app.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class HibernateUtil {
	
	public Session getSession(SessionFactory sessionFactory) {
		return sessionFactory.openSession();
	}

}
