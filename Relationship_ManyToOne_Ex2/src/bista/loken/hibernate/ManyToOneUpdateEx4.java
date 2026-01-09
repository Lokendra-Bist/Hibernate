package bista.loken.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ManyToOneUpdateEx4 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Employee e = sess.get(Employee.class, 504);
		if(e != null) {
			e.setEmpSal(e.getEmpSal() + 1000);
			Department dobj = e.getDept();
			if(dobj != null) {
				dobj.setDname("H R");
			}
			Transaction tx = sess.beginTransaction();
			try {
				sess.update(e);
				tx.commit();
				System.out.println("Record Updated!");
			} catch (Exception ex) {
				ex.printStackTrace();
				tx.rollback();
			}
		} else {
			System.out.println("Cannot Update The Record!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
