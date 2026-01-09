package bista.loken.hibernate;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertEx4 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Student s1 = sess.get(Student.class, 501);
		Student s2 = sess.get(Student.class, 502);
		
		if(s1 != null && s2 != null) {  //adding existing student in new course
			Course c1 = new Course();
			c1.setCourseId(103);
			c1.setCourseName("Java JEE");
			
			Set<Student> st = new HashSet<>();
			st.add(s1);
			st.add(s2);
			
			c1.setStudent(st);
			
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
