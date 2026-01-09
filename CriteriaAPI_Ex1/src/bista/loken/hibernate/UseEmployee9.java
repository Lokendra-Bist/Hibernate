package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

public class UseEmployee9 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Criteria ct = sess.createCriteria(Employee.class);
		Criterion crn1 = Restrictions.gt("empSal", 12000.0); 
		Criterion crn2 = Restrictions.like("empName", "B%");
		Criterion crn3 = Restrictions.and(crn1, crn2);
		ct.add(crn3);
		List<Employee> empList = ct.list();
		Iterator<Employee> it = empList.iterator();
		while(it.hasNext()) {
			Employee e = it.next();
			System.out.println(e);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
