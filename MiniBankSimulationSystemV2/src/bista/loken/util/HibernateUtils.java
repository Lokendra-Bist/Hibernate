package bista.loken.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtils {
	private static SessionFactory sf = null;
	
	static
	{
		try {
			Configuration cfg = new Configuration();
			
			cfg.configure("resources/hibernate.cfg.xml");
			
			sf = cfg.buildSessionFactory();
		}
		catch(ExceptionInInitializerError ex) {
			System.out.println("Error in Hibernate Util!");
			throw new ExceptionInInitializerError("Exception in SessionFactory Creation:: "+ex);
		}
	}
	
	public static SessionFactory getSessionFactory() {
		return sf;
	}
	
	public static void closeSessionFactory() {
		if(sf != null) {
			sf.close();
		}
	}
}
