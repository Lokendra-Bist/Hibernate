package bista.loken.hibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class SelectEx2 {
	public static void main(String []args) {
		Configuration cfg = new Configuration();
		System.out.println("Configuration Created!");
		
		cfg.configure();
		System.out.println("Configure Called!");
		
		SessionFactory sf = cfg.buildSessionFactory();
		System.out.println("Sf Created!");
		Session sess = sf.openSession();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Person Id:");
		int id = sc.nextInt();
		
		Address aobj = sess.get(Address.class, id);
		if(aobj != null) {
			Person pobj = aobj.getP();
			System.out.println("Person Details!");
			System.out.println(pobj.getPersonName()+"\t"+pobj.getPersonAge());
			System.out.println("Address Details!");
			System.out.println(aobj.getCity()+"\t"+aobj.getStreet());
		} else {
			System.out.println("Record Not Found!");
		}
		
		sess.close();
		sf.close();
		System.out.println("Done...!");
	}
}
