package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployeeUsingHQLEx2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Query qry = sess.createQuery("From Employee e order by e.empNo");
		int start = 0;
		int max = 3;
		while(true) {
			qry.setFirstResult(start);
			qry.setMaxResults(max);
			List<Employee> empList = qry.list();
			if(empList.size() == 0) {
				break;
			}
			System.out.println("Page No: "+(start/max+1));
			System.out.println("________________________________________________");
			Iterator<Employee> it = empList.iterator();
			while(it.hasNext()) {
				Employee e = it.next();
				System.out.println(e);
			}
			start += max;
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
