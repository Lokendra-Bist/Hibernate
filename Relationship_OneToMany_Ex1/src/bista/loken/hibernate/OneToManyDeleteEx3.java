package bista.loken.hibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToManyDeleteEx3 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter Dept No:");
		int dptno = sc.nextInt();
		
		Department dobj = sess.get(Department.class, dptno);
		if(dobj != null)
		{
			System.out.println("Record Found!");
			Transaction tx = sess.beginTransaction();
			try {
				sess.delete(dobj);
				System.out.println("Record Deleted..!");
				tx.commit();
			} catch (Exception ex) {
				ex.printStackTrace();
				tx.rollback();
			}
		} else {
			System.out.println("No Record Of Given Department No Present!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
