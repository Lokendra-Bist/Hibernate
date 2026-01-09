package bista.loken.hibernate;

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
		
		Person pobj = new Person();  //(Unidirectional) Address TO Person we cannot go through person to address bcoz we only give the reference variable in Address
		pobj.setPersonId(101);
		pobj.setPersonName("Loken");
		pobj.setPersonAge(24);
		
		Address aobj = new Address();
		aobj.setCity("Mnr");
		aobj.setStreet("Bhasi");
		aobj.setP(pobj);
		
		Transaction tx = sess.beginTransaction();
		try {
			sess.save(aobj);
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
