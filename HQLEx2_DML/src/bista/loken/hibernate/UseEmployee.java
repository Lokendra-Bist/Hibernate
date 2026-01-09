package bista.loken.hibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class UseEmployee {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		Scanner sc = new Scanner(System.in);
		
		try {
			Query qry = sess.createQuery("Update Employee set empSal = empSal + :amt");  
			System.out.println("Enter Amount: ");
			double amount = sc.nextDouble();
			qry.setParameter("amt", amount);
			Transaction tx = sess.beginTransaction();
			int result = qry.executeUpdate();
			if(result > 0) {
				System.out.println("Record Updated..!");
			} else {
				System.out.println("Cannot Update The Record..!");
			}
			tx.commit();
		}
		catch(Exception ex) {
			System.out.println("Exception Occurred!");
			ex.printStackTrace();	
		}
		finally {
			sess.close();
			sf.close();
			System.out.println("Done...!");
		}
	}
}
