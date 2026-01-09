package bista.loken.hibernate;

import java.util.List;
import java.util.Scanner;

import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToManyDeleteEx2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in); 
		System.out.println("Enter Amt:");
		double amt = sc.nextDouble();
		
		Query qry = sess.createQuery("From Employee e where e.empSal > :amount");
		qry.setParameter("amount", amt);
		List<Employee> empList = qry.list();
		if(empList.size() == 0)
		{
			System.out.println("No Record Of Given Salary Present!");
		} else {
			Transaction tx = sess.beginTransaction();
			try {
				for(Employee e:empList) {
					sess.delete(e);
					System.out.println("Deleted Employee: "+e.getEmpNo()+"\t"+e.getEmpSal());
				}
				tx.commit();
				System.out.println("Record Deleted..!");
			} catch (Exception ex) {
				ex.printStackTrace();
				tx.rollback();
			}
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
