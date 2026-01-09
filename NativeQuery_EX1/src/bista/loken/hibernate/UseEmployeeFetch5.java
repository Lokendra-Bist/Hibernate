package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.NativeQuery;
import org.hibernate.type.DoubleType;
import org.hibernate.type.StringType;

public class UseEmployeeFetch5 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		NativeQuery qry = sess.createNativeQuery("Select emp_name, emp_sal from employee");
		qry.addScalar("emp_name", StringType.INSTANCE);
		qry.addScalar("emp_sal", DoubleType.INSTANCE);
		List<Object[]> empList = qry.list();
		Iterator<Object[]> it = empList.iterator();
		while(it.hasNext()) {
			Object[] data = it.next();
			String name = (String)data[0];
			Double sal = (Double) data[1];
			System.out.println(name+"\t"+sal);
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
