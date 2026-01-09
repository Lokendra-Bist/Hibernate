package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.type.IntegerType;
import org.hibernate.type.StringType;

public class UseEmployeeFetch3 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		SQLQuery qry = sess.createSQLQuery("Select emp_no, emp_name from employee");
		qry.addScalar("emp_no", new IntegerType());
		qry.addScalar("emp_name", new StringType());
		List<Object[]> empList = qry.list();
		Iterator<Object[]> it = empList.iterator();
		while(it.hasNext()) {
			Object[] data = it.next();
			Integer eno = (Integer)data[0];
			String ename = (String)data[1];
			System.out.println(eno+"\t"+ename);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
