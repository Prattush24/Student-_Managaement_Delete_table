package com.kodnest.ThirdHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //steps
    	
    	//ste1 and 2
    	
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	//step 3
    	Session session = factory.openSession();
    	//step 4
    	Transaction transaction = session.beginTransaction();
    	//step5
    	//check whether data is present is db then delete
    	
		Student obj = session.get(Student.class, 1);
		if(obj!=null) {
			session.remove(obj);
			System.out.println("Student eleted Successfully");
			
		}
		else {
			System.out.println("Studnt doesnot Exist");
		}
    	transaction.commit();
    	session.close();
    	factory.close();
    }
}
