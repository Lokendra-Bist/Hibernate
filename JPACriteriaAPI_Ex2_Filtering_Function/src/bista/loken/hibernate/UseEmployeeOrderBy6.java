package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class UseEmployeeOrderBy6 {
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
//		Order order1 = cb.asc(root.get("empSal"));
//		Order order2 = cb.asc(root.get("empName"));
//		crq.orderBy(order1, order2);
		crq.orderBy(cb.asc(root.get("empSal")), cb.asc(root.get("empName")));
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
