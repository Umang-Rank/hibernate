package com.user;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateUtil;
import com.model.Book;

public class TestRetrive {
	
	public static void main(String[] args) {
		
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session ss=sf.openSession();
		
		
		Book book = ss.find(Book.class,1);
		System.out.println(book);
	}

}
