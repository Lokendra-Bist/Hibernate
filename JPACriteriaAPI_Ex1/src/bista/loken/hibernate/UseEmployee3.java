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
		CriteriaQuery<Object[]> crq = cb.createQuery(Object[].class);
		Root<Employee> root = crq.from(Employee.class);
		crq.multiselect(root.get("empName"), root.get("empSal"));
		Query<Object[]> qry = sess.createQuery(crq);
		List<Object[]> empList = qry.getResultList();
		Iterator<Object[]> it = empList.iterator();
		while(it.hasNext()) {
			Object[] data = it.next();
			String name = (String)data[0];
			Double sal = (Double)data[1];
			System.out.println(name+"\t"+sal);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
