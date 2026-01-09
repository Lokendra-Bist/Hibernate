package bista.loken.hibernate;

import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteEx3 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in);
		
		Department dobj = sess.get(Department.class, 101);
		if(dobj != null) {
			Set<Employee> staff = dobj.getStaff();
			Transaction tx= sess.beginTransaction();
			Iterator<Employee> it = staff.iterator();  //if we want to manipulate the data inside the collection or set we use the iterator if not it throw exception
			while(it.hasNext()) {
				Employee e = it.next();
				System.out.println(e.getEmpName()+"\t Delete (yes/no)?");
				String choice = sc.next();
				if(choice.equalsIgnoreCase("yes")) {
					it.remove();
				}
			}
			try {
				sess.update(dobj);
				tx.commit();
				System.out.println("Record Deleted!");
			} catch(Exception ex) {
				ex.printStackTrace();
				tx.rollback();
			}
		} else {
			System.out.println("Record Not Found!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
