package bista.loken.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteEx2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
	
		Student sobj = sess.get(Student.class, 501);  //it delete the record of student table and particular record of student_course table
		if(sobj != null) {
			Transaction tx= sess.beginTransaction();
			try {
				sess.delete(sobj);
				tx.commit();
				System.out.println("Record Deleted!");
			} catch(Exception ex) {
				ex.printStackTrace();
				tx.rollback();
			}
		} else {
			System.out.println("Record Not Found!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
