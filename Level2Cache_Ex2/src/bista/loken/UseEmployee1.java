package bista.loken;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployee1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess1 = sf.openSession();
		
		System.out.println("Calling get() First Time!");
		Employee e = sess1.get(Employee.class, 101);
		System.out.println("Name: " + e.getEmpName());
		System.out.println("Salary: " + e.getEmpSal());
		sess1.close();
		
		Session sess2 = sf.openSession();
		System.out.println("Calling get() Second Time!");
		Employee e2 = sess2.get(Employee.class, 101);
		System.out.println("Name: " + e2.getEmpName());
		System.out.println("Salary: " + e2.getEmpSal());
		sess2.close();
		
		sf.close();
	}
}
