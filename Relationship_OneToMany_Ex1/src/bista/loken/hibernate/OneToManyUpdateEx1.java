package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class OneToManyUpdateEx1 {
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
			System.out.println("Before Update: "+e);
			e.setEmpSal(e.getEmpSal() + e.getEmpSal() * 0.1);
			Transaction tx = sess.beginTransaction();
			sess.update(e);
			tx.commit();
			System.out.println("After Update: "+e);
		} else {
			System.out.println("Record Not Found!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
