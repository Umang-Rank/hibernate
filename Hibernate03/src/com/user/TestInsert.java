package com.user;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateUtil;
import com.entity.Aadhar;
import com.entity.Person;

public class TestInsert {
	
	public static void main(String[] args) {
		
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session ss=sf.openSession();
		Transaction tx=ss.beginTransaction();
		
//		Person p= new Person();
		Person p1 =ss.get(Person.class, 1);
		p1.setName("umang rank");
		
		ss.merge(p1);
		
		tx.commit();
		
	}

}
