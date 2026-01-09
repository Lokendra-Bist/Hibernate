package bista.loken.hibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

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
		Transaction tx = null;
		
		try {
			tx = sess.beginTransaction();
			
			for(int i = 1; i <= 9; i++) {
				System.out.println("Enter emp name: ");
				String empName = sc.next();
				System.out.println("Enter emp sal: ");
				double empSal = sc.nextDouble();
				
				Employee emp = new Employee();
				emp.setEmpName(empName);
				emp.setEmpSal(empSal);
				System.out.println("Saving Obj In Session!");
				sess.save(emp);
			}
			
			System.out.println("Commiting....!");
			tx.commit();
		}
		catch(Exception ex) {
			System.out.println("Exception Occurred!");
			ex.printStackTrace();
			tx.rollback();		
		}
		finally {
			sess.close();
			sf.close();
			System.out.println("Done...!");
		}
	}
}
