package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployeeFetchUsingSQL1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Query qry = sess.getNamedQuery("findEmpBySal");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Amt:");
		double amt = sc.nextDouble();
		qry.setParameter("x", amt);
		
		List<Object[]> empList = qry.list();
		Iterator<Object[]> it = empList.iterator();
		while(it.hasNext()) {
			Object[] data = it.next();
			System.out.println(data[0]+"\t"+data[1]);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
