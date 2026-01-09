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

public class UseEmployeeUpdate3 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		CriteriaBuilder crb = sess.getCriteriaBuilder();
		CriteriaUpdate<Employee> cru = crb.createCriteriaUpdate(Employee.class);
		Root<Employee> root = cru.from(Employee.class);
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Emp No:");
		int eno = sc.nextInt();
		System.out.println("Enter Salary:");
		double amt = sc.nextDouble();
		System.out.println("Enter Name:");
		String name = sc.next();
		
		cru.set(root.get("empSal"), amt);
		cru.set(root.get("empName"), name);
		cru.where(crb.equal(root.get("empNo"), eno));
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
