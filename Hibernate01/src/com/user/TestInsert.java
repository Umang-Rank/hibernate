package com.user;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateUtil;
import com.model.Book;

public class TestInsert {
	public static void main(String[] args) {
		
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session ss=sf.openSession();
		Transaction tx= ss.beginTransaction();
		
		Book b1=new Book();

		b1.setName("java");
		b1.setPrice(380);
		b1.setRating(4.6f);
		
		Book b2=new Book();
	
		b2.setName("python");
		b2.setPrice(230);
		b2.setRating(4.0f);
		
		Book b3 = new Book();
		
		b3.setName("aws");
		b3.setPrice(300);
		b3.setRating(3.9f);
		
		ss.persist(b1);
		ss.persist(b2);
		ss.persist(b3);
		
		tx.commit();
	}

}
