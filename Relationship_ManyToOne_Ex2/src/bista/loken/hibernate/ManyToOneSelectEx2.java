package bista.loken.hibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ManyToOneSelectEx2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Query<Employee> qry = sess.createQuery("From Employee");
		List<Employee> empList = qry.list();
		for(Employee e:empList) {
			System.out.println("Emp Details!");
			System.out.println(e.getEmpNo()+"\t"+e.getEmpName()+"\t"+e.getEmpSal());
			System.out.println("Dept Details!");
			Department dobj = e.getDept();
			System.out.println(dobj.getDeptno()+"\t"+dobj.getDname());
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
