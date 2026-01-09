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
		
		Course cobj = new Course();  //Course To Student
		cobj.setCourseId(101);
		cobj.setCourseName("Java SE");
		
		Student s1 = new Student();
		s1.setStudentId(501);
		s1.setStudentName("Loken");
		s1.setMarks(80);
		
		Student s2 = new Student();
		s2.setStudentId(502);
		s2.setStudentName("Harish");
		s2.setMarks(70);
		
		Set<Student> std = new HashSet<>();
		std.add(s1);
		std.add(s2);
		
		cobj.setStudent(std);
		
		Transaction tx = sess.beginTransaction();
		try {
			sess.save(cobj);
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
