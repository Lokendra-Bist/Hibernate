package bista.loken.hibernate;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToManyInsertEx2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Department dobj = sess.get(Department.class, 101);
		Set st = dobj.getStaff();

		Employee e1 = new Employee();
		e1.setEmpNo(504);
		e1.setEmpName("Pawan");
		e1.setEmpSal(75000.0);
		
		Employee e2 = new Employee();
		e2.setEmpNo(505);
		e2.setEmpName("Sagar");
		e2.setEmpSal(70000.0);
		
		Employee e3 = new Employee();
		e3.setEmpNo(506);
		e3.setEmpName("Bimal");
		e3.setEmpSal(60000.0);
		
		st.add(e1);
		st.add(e2);
		st.add(e3);
		
		dobj.setStaff(st);
		
		Transaction tx = sess.beginTransaction();
		try {
			sess.saveOrUpdate(dobj);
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
