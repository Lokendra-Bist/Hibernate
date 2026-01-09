package bista.loken.hibernate;

import java.util.Scanner;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaDelete;
import javax.persistence.criteria.Root;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class UseEmployeeDelete2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Emp No:");
		int eno = sc.nextInt();
		
		CriteriaBuilder crb = sess.getCriteriaBuilder();
		CriteriaDelete<Employee> crd = crb.createCriteriaDelete(Employee.class);
		Root<Employee> root = crd.from(Employee.class);
		crd.where(crb.equal(root.get("empNo"), eno));
		Query<Employee> qry = sess.createQuery(crd);
		Transaction tx = sess.beginTransaction();
		int ans = qry.executeUpdate();
		System.out.println("Record Deleted: "+ans);
		tx.commit();
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
