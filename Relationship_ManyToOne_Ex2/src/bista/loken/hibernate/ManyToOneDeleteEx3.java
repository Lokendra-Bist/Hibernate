package bista.loken.hibernate;

import java.util.List;
import java.util.Scanner;

import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ManyToOneDeleteEx3 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Department dobj = sess.get(Department.class, 101);
		if(dobj != null) {
			Transaction tx= sess.beginTransaction();
			try {
				sess.delete(dobj);
				tx.commit();
				System.out.println("Record Deleted!");
			} catch(Exception ex) {
				ex.printStackTrace();
				tx.rollback();
			}
		} else {
			System.out.println("Record Not Found!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
