package bista.loken;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployee2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess1 = sf.openSession();
		
		System.out.println("Calling get() First Time Through Session1!");
		Employee e = sess1.get(Employee.class, 101);
		if(e != null) {
			System.out.println("Name: " + e.getEmpName());
			System.out.println("Salary: " + e.getEmpSal());
			
			System.out.println("Calling get() Second Time Through Session1!");
			e = sess1.get(Employee.class, 101);
			System.out.println("Name: " + e.getEmpName());
			System.out.println("Salary: " + e.getEmpSal());
		} else {
			System.out.println("Record Not Found!");
		}
		
		Session sess2 = sf.openSession();
		System.out.println("Calling get() First Time Through Session2!");
		Employee e2 = sess2.get(Employee.class, 101);
		if(e2 != null) {
			System.out.println("Name: " + e2.getEmpName());
			System.out.println("Salary: " + e2.getEmpSal());
			
			System.out.println("Calling get() Second Time Through Session2!");
			e2 = sess2.get(Employee.class, 101);
			System.out.println("Name: " + e2.getEmpName());
			System.out.println("Salary: " + e2.getEmpSal());
		} else {
			System.out.println("Record Not Found!");
		}
		
		sess1.close();
		sess2.close();
		sf.close();
	}
}
