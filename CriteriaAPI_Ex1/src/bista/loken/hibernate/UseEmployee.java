package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployee {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Criteria ct = sess.createCriteria(Employee.class);
		List<Employee> empList = ct.list();
		Iterator<Employee> it = empList.iterator();
		while(it.hasNext()) {
			Employee employee = it.next();
			System.out.println(employee);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
