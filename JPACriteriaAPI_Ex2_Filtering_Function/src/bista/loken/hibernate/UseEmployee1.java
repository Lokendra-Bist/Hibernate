package bista.loken.hibernate;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class UseEmployee1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		CriteriaBuilder cb = sess.getCriteriaBuilder();
		CriteriaQuery<Long> crq = cb.createQuery(Long.class);  //count fun alyz return long value
		Root<Employee> rt = crq.from(Employee.class);
		crq.select(cb.count(rt));
		Query<Long> qry = sess.createQuery(crq);
		Long count = qry.getSingleResult();
		System.out.println("Total Employees: "+count);
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
