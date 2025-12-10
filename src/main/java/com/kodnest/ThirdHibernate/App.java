package com.kodnest.ThirdHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
    	Scanner sc = new Scanner(System.in);
      //Hibernate Steps 
    	//step1 and 2
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	//step3
    	Session session = factory.openSession();
    	//step 4
    	Transaction transaction = session.beginTransaction();
    	//step 5
    	System.out.println("Enter the Student Id: ");
    	Student obj = session.get(Student.class, sc.nextInt());
    	if(obj != null) {
    		session.remove(obj);
    		System.out.println("Student delete Successfully");
    	} else {
    		System.out.println("Student doesnot Exist");
    	} 
    	transaction.commit();
    	session.close();
    	factory.close();
    }
}
