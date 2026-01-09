package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.model.source.internal.hbm.RelationalValueSourceHelper.AbstractColumnsAndFormulasSource;
import org.hibernate.cfg.Configuration;

public class UseEmployeeInsert2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		SQLQuery qry = sess.createSQLQuery("insert into employee values (:eno, :name, :sal)");
		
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
