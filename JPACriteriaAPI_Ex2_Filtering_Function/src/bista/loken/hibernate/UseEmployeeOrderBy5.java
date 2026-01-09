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

public class UseEmployeeOrderBy5 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		CriteriaBuilder cb = sess.getCriteriaBuilder();
		CriteriaQuery<Employee> crq = cb.createQuery(Employee.class);  
		Root<Employee> root = crq.from(Employee.class);
		crq.select(root);
		crq.orderBy(cb.asc(root.get("empSal")));
		Query<Employee> qry = sess.createQuery(crq);
		List<Employee> empList = qry.getResultList();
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
