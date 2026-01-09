package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.type.IntegerType;
import org.hibernate.type.StringType;

public class UseEmployeeFetch_UsingPositionalParameter1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Amount:");
		double amt = sc.nextDouble();
		
		SQLQuery qry = sess.createSQLQuery("Select * from employee where emp_sal > ?");
		qry.addEntity(Employee.class);
		qry.setParameter(1, amt);
//		qry.setDouble(1, amt);
		List<Employee> empList = qry.list();
		Iterator<Employee> it = empList.iterator();
		while(it.hasNext()) {
			Employee e = it.next();
			System.out.println(e);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!!!");
	}
}
