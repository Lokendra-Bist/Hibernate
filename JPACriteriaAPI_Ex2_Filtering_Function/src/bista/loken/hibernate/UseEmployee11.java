package bista.loken.hibernate;

import java.util.Scanner;

import javax.persistence.NoResultException;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class UseEmployee11 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		CriteriaBuilder crb = sess.getCriteriaBuilder();
		CriteriaQuery<Object[]> crq = crb.createQuery(Object[].class);  
		Root<Employee> root = crq.from(Employee.class);
		crq.multiselect(root.get("empName"), root.get("empSal"));
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Emp No:");
		int eno = sc.nextInt();
		
		crq.where(crb.equal(root.get("empNo"), eno));
		try {
			Query<Object[]> qry = sess.createQuery(crq);
			Object[] data = qry.getSingleResult();
			String name = (String)data[0];
			Double sal = (Double)data[1];
			System.out.println(name+"\t"+sal);
		} catch (NoResultException ex) {
			System.out.println("Record Not Found!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
