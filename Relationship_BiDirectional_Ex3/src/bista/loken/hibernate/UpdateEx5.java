package bista.loken.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateEx5 {  
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Employee e = sess.get(Employee.class, 501);	
		Department dobj = sess.get(Department.class, 102);
		if(e != null && dobj!= null ) {
			e.setDept(dobj);
			Transaction tx = sess.beginTransaction();
			try {
				sess.update(e);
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
