package bista.loken;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UseEmployee3_BiDirectional {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Emp Name:");
		String name = sc.next();
		System.out.println("Enter Emp Sal:");
		double sal = sc.nextDouble();
		
		Employee e = new Employee();
		e.setEmpName(name);
		e.setEmpSal(sal);
		
		Transaction tx = sess.beginTransaction();
		sess.save(e);
		tx.commit();
		System.out.println("Record Saved!");
		
		sess.close();
		sf.close();
	}
}
