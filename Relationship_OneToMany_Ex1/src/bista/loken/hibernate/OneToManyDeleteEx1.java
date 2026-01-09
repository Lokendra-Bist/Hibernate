package bista.loken.hibernate;

import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class OneToManyDeleteEx1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter Emp Id:");
		int eid = sc.nextInt();
		
		Employee e = sess.get(Employee.class, eid);
		if(e != null)
		{
			Transaction tx = sess.beginTransaction();
			try {
				sess.delete(e);
				tx.commit();
				System.out.println("Record Deleted..!");
			} catch (Exception ex) {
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
