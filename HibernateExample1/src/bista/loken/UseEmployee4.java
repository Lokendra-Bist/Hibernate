package bista.loken;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UseEmployee4 {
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
			System.out.println("Enter emp id: ");
			int empNo = sc.nextInt();
			System.out.println("Enter emp name: ");
			String empName = sc.next();
			System.out.println("Enter emp sal: ");
			double empSal = sc.nextDouble();
			
			Employee emp = new Employee();
			emp.setEmpNo(empNo);
			emp.setEmpName(empName);
			emp.setEmpSal(empSal);
			System.out.println("Saving Obj In Session!");
			sess.save(emp);
			System.out.println("Calling commit");
			tx.commit();
			System.out.println("Waiting....!");
			System.in.read();
		}
		catch(Exception ex) {
			System.out.println("Exception Occurred!");
			ex.printStackTrace();
			if(tx != null) {
				tx.rollback();
				System.out.println("Rollback Done!");
			}
		}
		finally {
			sess.close();
			sf.close();
			System.out.println("Done.....!!");
		}
	}
}
