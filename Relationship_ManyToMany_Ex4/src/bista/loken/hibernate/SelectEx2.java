package bista.loken.hibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class SelectEx2 {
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
		if(courseList.size() != 0) {
			for(Course cobj:courseList) {
				System.out.println("_____________________________________________________________");
				System.out.println("Course Id: " + cobj.getCourseId());
				System.out.println("Course Name: " + cobj.getCourseName());
				System.out.println("_____________________________________________________________");
				for(Student s:cobj.getStudent()) {
					System.out.println("Id: " + s.getStudentId());
					System.out.println("Name: " + s.getStudentName());
					System.out.println("Marks: "+s.getMarks());
					System.out.println();
				}
			}
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
