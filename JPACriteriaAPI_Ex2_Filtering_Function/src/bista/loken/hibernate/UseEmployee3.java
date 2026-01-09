package bista.loken.hibernate;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class UseEmployee3 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		CriteriaBuilder cb = sess.getCriteriaBuilder();
		CriteriaQuery<Double> crq = cb.createQuery(Double.class);  
		Root<Employee> rt = crq.from(Employee.class);
		crq.select(cb.avg(rt.get("empSal")));
		Query<Double> qry = sess.createQuery(crq);
		Double maxSal = qry.getSingleResult();
		System.out.println("Average Salary: "+maxSal);
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
