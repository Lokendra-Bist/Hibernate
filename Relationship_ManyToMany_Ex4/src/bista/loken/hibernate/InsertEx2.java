package bista.loken.hibernate;

import java.util.HashSet;
import java.util.Set;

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
		
		Course cobj = new Course();	//Student To Course
		cobj.setCourseId(102);
		cobj.setCourseName("Python");
		
		Student s1 = new Student();
		s1.setStudentId(503);
		s1.setStudentName("Binod");
		s1.setMarks(75);
		
		Student s2 = new Student();
		s2.setStudentId(504);
		s2.setStudentName("Bimal");
		s2.setMarks(60);
		
		Set<Course> st = new HashSet<>();
		st.add(cobj);
		s1.setCourse(st);
		s2.setCourse(st);
		
		Transaction tx = sess.beginTransaction();
		try {
			sess.save(s1);
			sess.save(s2);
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
