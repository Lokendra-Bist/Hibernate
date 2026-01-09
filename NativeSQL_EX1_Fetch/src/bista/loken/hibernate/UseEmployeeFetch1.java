package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployeeFetch1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		SQLQuery qry = sess.createSQLQuery("Select * from employee");
		List empList = qry.list();
		Iterator it = empList.iterator();
		while(it.hasNext()) {
			Object[] data = (Object[]) it.next();
			System.out.println(data[0]+"\t"+data[1]+"\t"+data[2]);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
