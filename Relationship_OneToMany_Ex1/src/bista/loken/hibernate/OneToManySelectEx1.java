package bista.loken.hibernate;

import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class OneToManySelectEx1 {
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
			System.out.println(dobj.getDeptno()+"\t"+dobj.getDname());
			System.out.println("____________________________________________________");
			Set staff = dobj.getStaff();
			for(Object o:staff) {
				Employee e = (Employee)o;
				System.out.println(e.getEmpNo()+"\t"+e.getEmpName()+"\t"+e.getEmpSal()+"\t"+e.getDno());
			}
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
