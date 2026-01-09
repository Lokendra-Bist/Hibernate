package bista.loken.hibernate;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertEx1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Department dobj = new Department();
		dobj.setDeptno(101);
		dobj.setDname("Information Tech");
		
		Employee e1 = new Employee();
		e1.setEmpNo(501);
		e1.setEmpName("Loken");
		e1.setEmpSal(90000.0);
		
		Employee e2 = new Employee();
		e2.setEmpNo(502);
		e2.setEmpName("Harish");
		e2.setEmpSal(80000.0);
		
		Employee e3 = new Employee();
		e3.setEmpNo(503);
		e3.setEmpName("Binod");
		e3.setEmpSal(65000.0);
		
		Set<Employee> staff = new HashSet<>();
		staff.add(e1);
		staff.add(e2);
		staff.add(e3);
		
		dobj.setStaff(staff);
		
		Transaction tx = sess.beginTransaction();
		try {
			sess.save(dobj);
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
