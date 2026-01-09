package bista.loken.hibernate;

import java.util.List;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class OneToManySelectEx2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Query<Department> qry = sess.createQuery("From Department");
		List<Department> deptList = qry.list();
		for(Department dobj:deptList)
		{
			System.out.println(dobj.getDeptno()+"\t"+dobj.getDname());
			System.out.println("___________________________________________________");
			Set staff = dobj.getStaff();
			for(Object o:staff) {
				Employee e = (Employee)o;
				System.out.println(e);
			}
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
