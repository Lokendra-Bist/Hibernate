package bista.loken.hibernate;

import java.util.Iterator;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteEx3 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
	
		Course cobj = sess.get(Course.class, 102);  //it delete the record from all table if the user is enrolled in a single course if not do not delete from the student table 
		if(cobj != null) {
			System.out.println("Record Found!");
			Transaction tx= sess.beginTransaction();
			try {
				Set<Student> sobj = cobj.getStudent();
				Iterator<Student> it = sobj.iterator();
				while(it.hasNext()) {
					Student st = it.next();
					if(st.getCourse().size() == 1) { 
						sess.delete(st); //In this statement if the course size is 1 it delete the student 
					} else {
						st.getCourse().remove(cobj); //it delete the course from the set of student
					}
				}
				sess.delete(cobj);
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
