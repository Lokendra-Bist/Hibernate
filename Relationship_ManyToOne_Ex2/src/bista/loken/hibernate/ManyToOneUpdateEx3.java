package bista.loken.hibernate;

import java.util.Scanner;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ManyToOneUpdateEx3 {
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
		int dno = sc.nextInt();
		
		Department dobj = sess.get(Department.class, dno);
		if(dobj != null) {
			System.out.println("Before Update, Dept Name is: "+dobj.getDname());
			dobj.setDname("Production");
			Transaction tx = sess.beginTransaction();
			try {
				sess.update(dobj);
				tx.commit();
				System.out.println("After Update Dept Name is: "+dobj.getDname());
			} catch (Exception ex) {
				ex.printStackTrace();
				tx.rollback();
			}
		} else {
			System.out.println("Cannot Update!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
