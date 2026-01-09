package bista.loken.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateEx4 {  
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Department dobj = sess.get(Department.class, 102);	//this save the record from child to parent
		if(dobj != null) {
			Employee e1 = new Employee();
			e1.setEmpNo(508);
			e1.setEmpName("Sundar");
			e1.setEmpSal(70000.0);
			e1.setDept(dobj);
			
			Employee e2 = new Employee();
			e2.setEmpNo(509);
			e2.setEmpName("Lokesh");
			e2.setEmpSal(55000.0);
			e2.setDept(dobj);

			Transaction tx = sess.beginTransaction();
			try {
				sess.save(e1);
				sess.save(e2);
				tx.commit();
				System.out.println("Record Updated!");
			} catch (Exception ex) {
				ex.printStackTrace();
				tx.rollback();
			}
		} else {
			System.out.println("Cannot Update!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
