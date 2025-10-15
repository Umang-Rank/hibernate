package com.user;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateUtil;
import com.entity.Employee;

public class Insert {
	
	public static void main(String[] args) {
		
		SessionFactory sf= HibernateUtil.getSessionFactory();
		Session ss=sf.openSession();
		Transaction tx=ss.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter total number of employee ");
		int n=sc.nextInt();
		
		Employee e[]=new Employee[10];
		
		for(int i=0;i<n;i++) {
			e[i] = new Employee();
			
			System.out.println("enter name : ");
			e[i].setName(sc.next()+sc.nextLine());
			
			System.out.println("enter salary : ");
			e[i].setSalary(sc.nextInt());
			
			ss.persist(e[i]);
			
		}
		tx.commit();
	}

}
