package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

public class UseEmployee3 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Criteria ct = sess.createCriteria(Employee.class);
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Amount: ");
		int id = scanner.nextInt();
		Criterion crn = Restrictions.eq("empNo", id); //eq means equal
		ct.add(crn);
		List<Employee> empList = ct.list();
		if(empList.size() == 0) {
			System.out.println("Record Not FOund...!");
		} else {
			Iterator<Employee> it = empList.iterator();
			Employee employee = it.next();
			System.out.println(employee);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
