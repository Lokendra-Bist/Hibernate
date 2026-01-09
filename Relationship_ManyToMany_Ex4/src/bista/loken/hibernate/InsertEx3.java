package bista.loken.hibernate;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertEx3 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Student s1 = new Student();
		s1.setStudentId(505);
		s1.setStudentName("Hacker");
		s1.setMarks(50);
		
		Course c1 = sess.get(Course.class, 101);
		Course c2 = sess.get(Course.class, 102);
		
		if(c1 != null && c2 != null) {
			Set<Course> st = new HashSet<>();
			st.add(c1);
			st.add(c2);
			
			s1.setCourse(st);
			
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
		} else {
			System.out.println("Failed To Insert!");
		}
			
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
