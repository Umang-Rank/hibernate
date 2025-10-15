package com.user;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.config.HibernateUtil;
import com.model.Laptop;
import com.model.Student;

public class TestInsert {
	
	public static void main(String[] args) {
		
		SessionFactory sf=HibernateUtil.getSessionFactory();
		Session ss= sf.openSession();
		Transaction tx = ss.beginTransaction();
		
		Laptop l1=new Laptop();
		l1.setId(1);
		l1.setName("asus");
		l1.setPrice(40000);
		
		Laptop l2= new Laptop();
		l2.setId(2);
		l2.setName("lenovo");
		l2.setPrice(37000);
		
		Laptop l3= new Laptop();
		l3.setId(3);
		l3.setName("hp");
		l3.setPrice(27000);
		
		List<Laptop> list1= new ArrayList<Laptop>();
		list1.add(l1);
		list1.add(l2);
		list1.add(l3);
		
		Student s1= new Student();
		s1.setRoll(111);
		s1.setAddr("pune");
		s1.setName("umang");
		s1.setLaptops(list1);
		
		
		Laptop l4= new Laptop();
		l4.setId(4);
		l4.setName("vivobook");
		l4.setPrice(61000);
		
		Laptop l5= new Laptop();
		l5.setId(5);
		l5.setName("dell");
		l5.setPrice(41000);
		
		List<Laptop> list2 = new ArrayList<Laptop>();
		list2.add(l4);
		list2.add(l5);
		
		Student s2= new Student();
		s2.setRoll(222);
		s2.setName("harsh");
		s2.setAddr("ahmedabad");
		s2.setLaptops(list2);
		
		ss.persist(s1);
		ss.persist(s2);
		
		tx.commit();
		
	}

}
