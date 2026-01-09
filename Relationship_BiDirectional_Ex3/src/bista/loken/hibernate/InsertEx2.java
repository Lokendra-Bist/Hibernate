package bista.loken.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertEx2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Department dobj = new Department();
		dobj.setDeptno(102);
		dobj.setDname("Finance");
		
		Employee e1 = new Employee();
		e1.setEmpNo(504);
		e1.setEmpName("Aryan");
		e1.setEmpSal(80000.0);
		e1.setDept(dobj);
		
		Employee e2 = new Employee();
		e2.setEmpNo(505);
		e2.setEmpName("Bimal");
		e2.setEmpSal(75000.0);
		e2.setDept(dobj);
		
		Transaction tx = sess.beginTransaction();
		try {
			sess.save(e1);
			sess.save(e2);
			tx.commit();
			System.out.println("Records Saved..!");
		} catch(Exception ex) {
			ex.printStackTrace();
			tx.rollback();
			System.out.println("RollBack...!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
