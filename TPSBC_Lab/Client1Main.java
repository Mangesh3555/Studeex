package TPSBC_Lab;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Client1Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration c=new Configuration();
		SessionFactory sf=c.configure().buildSessionFactory();
		Session s=sf.openSession();
		Transaction t=s.beginTransaction();
		
		//Transient
		Address a1=new Address("pune","India","413701");
		Address a2=new Address("satara","india","574145");
		Date d1=new Date(14, 01, 2003);
		Date d2=new Date(25, 05, 2002);
		
		PrimaryStudent p1 = new PrimaryStudent(1,"saurabh",a1,d1,"A+");
		
        SecondaryStudent s1 = new SecondaryStudent(2,"Rohit",a2,d2,95);
        
        //persistence
		s.save(p1);
		s.save(s1);
		
		
		t.commit();
		s.close();
		sf.close();
	

	}

}
