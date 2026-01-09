package bista.loken.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateEx1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Department dobj = sess.get(Department.class, 101);	
		if(dobj != null) {
			System.out.println(dobj);
			dobj.setDname("Production");
			Transaction tx = sess.beginTransaction();
			try {
				sess.update(dobj);
				tx.commit();
				System.out.println("Record Updated!");
			} catch (Exception ex) {
				ex.printStackTrace();
				tx.rollback();
			}
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
