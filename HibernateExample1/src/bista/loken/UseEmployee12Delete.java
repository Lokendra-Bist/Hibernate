package bista.loken;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UseEmployee12Delete {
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
				Employee e = new Employee();
				e.setEmpNo(empNo);
				tx = sess.beginTransaction();
				System.out.println("Calling Delete!");
				sess.delete(e);
				System.out.println("Calling Commit!");
				tx.commit();
				System.out.println("Record Deleted!");	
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
