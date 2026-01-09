package bista.loken.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateEx3 {	
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Department dobj = sess.get(Department.class, 101);	//this save the record from parent to child
		if(dobj != null) {
			Employee e1 = new Employee();
			e1.setEmpNo(506);
			e1.setEmpName("Chetan");
			e1.setEmpSal(85000.0);
			e1.setDept(dobj);
			
			Employee e2 = new Employee();
			e2.setEmpNo(507);
			e2.setEmpName("Hacker");
			e2.setEmpSal(60000.0);
			e2.setDept(dobj);
			
			dobj.getStaff().add(e1);
			dobj.getStaff().add(e2);

			Transaction tx = sess.beginTransaction();
			try {
				sess.update(dobj);
				tx.commit();
				System.out.println("Record Updated!");
			} catch (Exception ex) {
				ex.printStackTrace();
				tx.rollback();
			}
		} else {
			System.out.println("Cannot Update!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
