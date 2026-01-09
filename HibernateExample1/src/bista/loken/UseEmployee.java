package bista.loken;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployee {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter emp no: ");
		int eno = sc.nextInt();
		
		System.out.println("Calling get First Time");
		Employee e = (Employee)sess.get(bista.loken.Employee.class, eno);
		System.out.println("We got obj of class: "+e.getClass().getName());
		if(e != null) {
			System.out.println("Emp no:"+e.getEmpNo());
			System.out.println("Ename: "+e.getEmpName());
			System.out.println("Sal: "+e.getEmpSal());
		} else{
			System.out.println("Records Not Found!");
		}
		
		System.out.println("Calling get Second Time");
		e = (Employee)sess.get(bista.loken.Employee.class, eno);
		if(e != null) {
			System.out.println("Emp no:"+e.getEmpNo());
			System.out.println("Ename: "+e.getEmpName());
			System.out.println("Sal: "+e.getEmpSal());
		} else {
			System.out.println("Records Not Found!");
		}
		
		System.out.println("Calling get Third Time");
		e = (Employee)sess.get(bista.loken.Employee.class, eno+1);
		if(e != null) {
			System.out.println("Emp no:"+e.getEmpNo());
			System.out.println("Ename: "+e.getEmpName());
			System.out.println("Sal: "+e.getEmpSal());
		} else {
			System.out.println("Records Not Found!");
		}
		sess.close();
		sf.close();
	}
}
