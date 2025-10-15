package com.user;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateUtil;
import com.entity.Employee;

public class Delete {
	
	public static void main(String[] args) {
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session ss=sf.openSession();
		Transaction tx= ss.beginTransaction();
		
		Employee e= new Employee();
		e.setId(1);
		
		ss.remove(e);
		tx.commit();
	}

}
