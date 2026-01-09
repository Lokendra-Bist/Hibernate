package bista.loken.hibernate;

import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class OneToManyUpdateEx3 {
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
			System.out.println("Before Update,dName is: "+dobj.getDname());
			dobj.setDname("Production");
			Set staff = dobj.getStaff();
			for(Object o:staff) {
				Employee e = (Employee)o;
				e.setEmpSal(e.getEmpSal() + 1000);
			}
			Transaction tx = sess.beginTransaction();
			sess.update(dobj);
			tx.commit();
			System.out.println("After Update: "+dobj.getDname());
		} else {
			System.out.println("Cannot Update!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
