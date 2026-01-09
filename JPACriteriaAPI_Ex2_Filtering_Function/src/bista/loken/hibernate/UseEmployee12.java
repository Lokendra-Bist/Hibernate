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

public class UseEmployee12 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		CriteriaBuilder crb = sess.getCriteriaBuilder();
		CriteriaQuery<Employee> crq = crb.createQuery(Employee.class);  
		Root<Employee> root = crq.from(Employee.class);
		crq.select(root);
		crq.where(crb.between(root.get("empSal"), 11000, 18000));
		Query<Employee> qry = sess.createQuery(crq);
		List<Employee> empList = qry.getResultList();
		Iterator<Employee> it = empList.iterator();
		while (it.hasNext()) {
			Employee e = it.next();
			System.out.println(e);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
