package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployee2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		try {
			Query qry = sess.createQuery("Select e.empName, e.empSal from Employee e");
			List list = qry.list();
			Iterator it = list.iterator();
			while(it.hasNext()) {
				Object [] data = (Object[])it.next();
				System.out.println("Name: "+data[0]);
				System.out.println("Sal: "+data[1]);
			}
		}
		catch(Exception ex) {
			System.out.println("Exception Occurred!");
			ex.printStackTrace();	
		}
		finally {
			sess.close();
			sf.close();
			System.out.println("Done...!");
		}
	}
}
