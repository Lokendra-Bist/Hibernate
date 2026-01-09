package bista.loken;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UseEmployee10Merge {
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
		
		System.out.println("Enter emp id: ");
		int empNo = sc.nextInt();
		
		try {
				tx = sess.beginTransaction();
				Employee e = (Employee)sess.get(Employee.class, empNo);
				System.out.println("Enter emp name: ");
				String empName = sc.next();
				System.out.println("Enter emp sal: ");
				double empSal = sc.nextDouble();
//				Employee e = new Employee();
//				e.setEmpNo(empNo);
				e.setEmpName(empName);
				e.setEmpSal(empSal);
				System.out.println("Merging Obj In Session!");
				sess.merge(e);
				System.out.println("Updating in DB");
				tx.commit();
				System.out.println("Record Updated!");
			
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
