package bista.loken.hibernate;

import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class UseEmployee6 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		Scanner sc = new Scanner(System.in);
		
		try {
			System.out.println("Enter EmpNo: ");
			int empno = sc.nextInt();
			System.out.println("Enter EmpSal: ");
			double empsal = sc.nextDouble();
			Query qry = sess.createQuery("Select e.empName, e.empSal from Employee e Where e.empNo > :eno and e.empSal > :sal");
//			qry.setParameter("eno", empno);
//			qry.setParameter("sal", empsal);
			qry.setInteger("eno", empno);
			qry.setDouble("sal", empsal);
			List<Object []> list = qry.list();
			Iterator<Object []> it = list.iterator();
			while(it.hasNext()) {
				Object[] data = it.next();
				System.out.println(data[0]+"\t"+data[1]);
			}
		}
		catch(Exception ex) {
			System.out.println("Exception Occurred!");
			ex.printStackTrace();	
		}
		finally {
			sess.close();
			sf.close();
			System.out.println("Done...!");
		}
	}
}
