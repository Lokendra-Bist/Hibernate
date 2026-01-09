package bista.loken.hibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ManyToOneUpdateEx2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in);
		Query qry = sess.createQuery("Update Employee set dno = :deptno where empNo = :eno");
		System.out.println("Enter Emp No:");
		int empNo = sc.nextInt();
		System.out.println("Enter Dept No:");
		int deptNo = sc.nextInt();
		qry.setParameter("deptno", deptNo);
		qry.setParameter("eno", empNo);
		Transaction tx = sess.beginTransaction();
		try {
			int rows = qry.executeUpdate();
			tx.commit();
			System.out.println("Record Updated: "+rows);
		} catch (Exception ex) {
			ex.printStackTrace();
			tx.rollback();
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
