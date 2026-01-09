package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployeeFetch2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		SQLQuery qry = sess.createSQLQuery("Select * from employee");
		qry.addEntity(Employee.class);
		List<Employee> empList = qry.list();
		Iterator<Employee> it = empList.iterator();
		while(it.hasNext()) {
			Employee e = it.next();
//			System.out.println(e);
			System.out.println(e.getEmpNo()+"\t"+e.getEmpName()+"\t"+e.getEmpSal());
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
