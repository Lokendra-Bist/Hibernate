package bista.loken.hibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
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
		boolean flag = true;
		Transaction tx = null;
		
		try {
			tx = sess.beginTransaction();
			System.out.println("Enter emp id: ");
			int empNo = sc.nextInt();
			System.out.println("Enter emp name: ");
			String empName = sc.next();
			System.out.println("Enter emp sal: ");
			double empSal = sc.nextDouble();
			System.out.println("Enter deptno: ");
			int deptno = sc.nextInt();
			
			Employee emp = new Employee();
			emp.setEmpNo(empNo);
			emp.setEmpName(empName);
			emp.setEmpSal(empSal);
			emp.setDeptno(deptno);
			System.out.println("Saving Obj In Session!");
			sess.save(emp);
			System.out.println("Calling flush");
			sess.flush();
			System.out.println("Waiting....!");
			System.in.read();

		}
		catch(Exception ex) {
			System.out.println("Exception Occurred!");
			ex.printStackTrace();
			flag = false;
		}
		finally {
			if(tx != null)
			{
				if(flag == true) {
					tx.commit();
					System.out.println("Obj saved sucessfully!");
				} else {
					tx.rollback();
					System.out.println("Cannot save the obj!");
				}
			}
			sess.close();
			sf.close();
		}
	}
}
