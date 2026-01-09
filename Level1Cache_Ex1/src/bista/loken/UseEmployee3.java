package bista.loken;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployee3 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		System.out.println("Calling get() First Time!");
		Employee e = sess.get(Employee.class, 101);
		if(e != null) {
			System.out.println("Name: " + e.getEmpName());
			System.out.println("Salary: " + e.getEmpSal());
			
			System.out.println("Calling get() Second Time!");
			e = sess.get(Employee.class, 101);
			System.out.println("Name: " + e.getEmpName());
			System.out.println("Salary: " + e.getEmpSal());
			sess.evict(e); //this remove the data from the local cache
			
			System.out.println("Calling get() Third Time!");
			e = sess.get(Employee.class, 101);
			System.out.println("Name: " + e.getEmpName());
			System.out.println("Salary: " + e.getEmpSal());
		} else {
			System.out.println("Record Not Found!");
		}
		
		sess.close();
		sf.close();
	}
}
