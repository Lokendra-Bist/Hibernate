package bista.loken.hibernate;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertEx6 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Query qry = sess.createQuery("From Course");
		List<Course> courseList = qry.list();
		Student s1 = sess.get(Student.class, 506);
		for(Course c:courseList) {
			s1.getCourse().add(c); //this will not give exception bcoz we only traverse with courseList and we add the data to student not in course, so it is error free code
		}
		
		Transaction tx = sess.beginTransaction();
		try {
			sess.save(s1);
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
