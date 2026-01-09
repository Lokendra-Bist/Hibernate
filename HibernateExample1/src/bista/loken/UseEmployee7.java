package bista.loken;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UseEmployee7 {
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
			Employee e = (Employee)sess.get(bista.loken.Employee.class, empNo);
			if(e != null) {
				System.out.println("Enter emp name: ");
				String empName = sc.next();
				System.out.println("Enter emp sal: ");
				double empSal = sc.nextDouble();
				e.setEmpName(empName);
				e.setEmpSal(empSal);
				System.out.println("Updating Obj In Session!");
				sess.update(e);
				System.out.println("Updating in DB");
				tx.commit();
				System.out.println("Record Updated!");
			} else {
				System.out.println("Record Not Found!");
			}
			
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
