package TPSBC_Lab;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class client2_getDetail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration c=new Configuration();
		SessionFactory sf=c.configure().buildSessionFactory();
		Session s=sf.openSession();
		Transaction t=s.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Roll number:");
		int rollNo=sc.nextInt();
		
		//Get the employee object with given empid
		Student s1=(Student) s.get(Student.class, rollNo);
		System.out.println(s1);
		
	
		
		t.commit();
		s.close();
		sf.close();

	}

}
