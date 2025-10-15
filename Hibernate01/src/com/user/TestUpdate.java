package com.user;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateUtil;
import com.model.Book;

public class TestUpdate {
	
	public static void main(String[] args) {
		
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session ss= sf.openSession();
		Transaction tx=ss.beginTransaction();
		
		Book b1=new Book();
		
		b1=ss.find(Book.class, 2);
		b1.setName("umang");
		ss.merge(b1);
		tx.commit();
	
	}

}
