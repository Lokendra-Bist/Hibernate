package bista.loken.hibernate;

import java.util.Scanner;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaUpdate;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class UseEmployeeUpdate1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Salary:");
		double amt = sc.nextDouble();
		
		CriteriaBuilder crb = sess.getCriteriaBuilder();
		CriteriaUpdate<Employee> cru = crb.createCriteriaUpdate(Employee.class);
		Root<Employee> root = cru.from(Employee.class);
		cru.set(root.get("empSal"), amt);
		Query<Employee> qry = sess.createQuery(cru);
		Transaction tx = sess.beginTransaction();
		int ans = qry.executeUpdate();
		System.out.println("Record Updated: "+ans);
		tx.commit();
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
