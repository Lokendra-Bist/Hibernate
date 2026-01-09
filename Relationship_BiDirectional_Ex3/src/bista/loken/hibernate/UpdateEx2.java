package bista.loken.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateEx2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Employee e = sess.get(Employee.class, 501);
		if(e != null) {
			System.out.println(e);
			e.setEmpSal(e.getEmpSal() + 2000);
			Transaction tx = sess.beginTransaction();
			try {
				sess.update(e);
				tx.commit();
				System.out.println("Emp Record Updated!");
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
