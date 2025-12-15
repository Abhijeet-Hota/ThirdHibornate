package com.kodnest.ThirdHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
   
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

    	// step 3
    	Session session = factory.openSession();

    	// step 4
    	Transaction transaction = session.beginTransaction();

    	// step 5
    	// check whether data is present in DB; if present then delete
    	Student obj = session.get(Student.class, 1);

    	if (obj != null) {
    	    session.remove(obj);
    	    System.out.println("Student deleted successfully");
    	} else {
    	    System.out.println("Student does not exist");
    	}
    	
    	transaction.commit();
    	session.close();
    	factory.close();
    }
}
  
