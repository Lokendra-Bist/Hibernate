package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class UseEmployee2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		CriteriaBuilder cb = sess.getCriteriaBuilder();
		CriteriaQuery<String> crq = cb.createQuery(String.class);
		Root<Employee> rt = crq.from(Employee.class);
		crq.select(rt.get("empName"));
		Query<String> qry = sess.createQuery(crq);
		List<String> empList = qry.getResultList();
		Iterator<String> it = empList.iterator();
		while(it.hasNext()) {
			String name = it.next();
			System.out.println(name);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
