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
		Session sess = sf.openSession();
		
		Employee e = sess.get(Employee.class, 101);
		if(e != null) {
			System.out.println("Emp no:"+e.getEmpNo());
			System.out.println("Ename: "+e.getEmpName());
			System.out.println("Sal: "+e.getEmpSal());
		} else{
			System.out.println("Records Not Found!");
		}

		sess.close();
		sf.close();
	}
}
