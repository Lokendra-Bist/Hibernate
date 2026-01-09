package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;

public class UseEmployeeUsingHQLEx1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Query qry = sess.createQuery("From Employee e order by e.empNo");
		qry.setFirstResult(0);
		qry.setMaxResults(3);
		List<Employee> empList = qry.list();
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
