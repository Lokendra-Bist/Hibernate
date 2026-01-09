package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class UseEmployeeGroupBy8 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		CriteriaBuilder cb = sess.getCriteriaBuilder();
		CriteriaQuery<Object[]> crq = cb.createQuery(Object[].class);  
		Root<Employee> root = crq.from(Employee.class);
		crq.multiselect(root.get("empSal"), cb.count(root.get("empSal")));
		crq.groupBy(root.get("empSal"));
//		Predicate p = cb.greaterThan(root.get("empSal"), 11000.0);
//		crq.having(p);
		crq.having(cb.greaterThan(root.get("empSal"), 11000.0));
		Query<Object[]> qry = sess.createQuery(crq);
		List<Object[]> empList = qry.getResultList();
		Iterator<Object[]> it = empList.iterator();
		while(it.hasNext()) {
			Object[] data = it.next();
			Double sal = (Double)data[0];
			Long count = (Long)data[1];
			System.out.println(sal+"\t"+count);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
