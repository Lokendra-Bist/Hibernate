package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class OneToManyDeleteEx4 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Query qry = sess.createQuery("From Department");
		List<Department> deptList = qry.list();
		Iterator<Department> it = deptList.iterator();
		Transaction tx = sess.beginTransaction();
		while(it.hasNext()) {
			Department dobj = it.next();
			sess.delete(dobj);
		}
		tx.commit();
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
