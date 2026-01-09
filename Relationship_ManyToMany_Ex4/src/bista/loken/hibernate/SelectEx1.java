package bista.loken.hibernate;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class SelectEx1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Course cobj = sess.get(Course.class, 101);
		if(cobj != null) {
			System.out.println("Course Id: " + cobj.getCourseId());
			System.out.println("Course Name: " + cobj.getCourseName());
			System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
			for(Student s:cobj.getStudent()) {
				System.out.println("Id: " + s.getStudentId());
				System.out.println("Name: " + s.getStudentName());
				System.out.println("Marks: "+s.getMarks());
				System.out.println();
			}
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
