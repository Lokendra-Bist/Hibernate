package bista.loken.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ManyToOneSelectEx1 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Employee e = sess.get(Employee.class, 501);
		if(e != null) {
			System.out.println("Employee Details!");
			System.out.println(e.getEmpNo()+"\t"+e.getEmpName()+"\t"+e.getEmpSal());
			System.out.println("Retrieving Department!");
			Department dobj = e.getDept();
			System.out.println(dobj.getDeptno()+"\t"+dobj.getDname());
		} 
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
