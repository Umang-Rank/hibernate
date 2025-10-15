package com.user;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateUtil;
import com.model.Book;

public class TestDelete {
	
	public static void main(String[] args) {
		
		SessionFactory sf= HibernateUtil.getSessionFactory();
		Session ss=sf.openSession();
		Transaction tx=ss.beginTransaction();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter id to remove book details ");
		int n=sc.nextInt();
		Book b= new Book();
		b.setId(n);
		
		ss.remove(b);
		tx.commit();
	}

}
