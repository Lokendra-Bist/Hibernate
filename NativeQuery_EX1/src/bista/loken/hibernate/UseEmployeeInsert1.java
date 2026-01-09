package bista.loken.hibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;

public class UseEmployeeInsert1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		NativeQuery qry = sess.createNativeQuery("insert into employee values (:eno, :name, :sal)");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter id, name, and sal:");
		int id = sc.nextInt();
		String name = sc.next();
		double sal = sc.nextDouble();
		
		qry.setParameter("eno", id);
		qry.setParameter("name", name);
		qry.setParameter("sal", sal);
		Transaction tx= sess.beginTransaction();
		int ans = qry.executeUpdate();
		System.out.println("Record Inserted: "+ ans);
		tx.commit();
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
