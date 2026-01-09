package bista.loken.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertEx5_1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Student s1 = sess.get(Student.class, 504);
		
		if(s1 != null) {  //adding existing student in Existing another course vice-versa of ex5
			Course c1 = sess.get(Course.class, 101);
			
			c1.getStudent().add(s1);
			
			Transaction tx = sess.beginTransaction();
			try {
				sess.save(c1);
				tx.commit();
				System.out.println("Records Saved..!");
			} catch(Exception ex) {
				ex.printStackTrace();
				tx.rollback();
				System.out.println("RollBack...!");
			}
		} else {
			System.out.println("Failed To Insert!");
		}
			
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
