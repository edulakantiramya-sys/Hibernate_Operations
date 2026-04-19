package com.embeddable;

import org.hibernate.SessionFactory;
import org.hibernate.Session;
import com.hibUtil;
import com.model.car;
import com.model.carId;

public class Application {
public static void main(String[] args)
{
	hibUtil hib=new hibUtil();
	SessionFactory sessionfactory=hib.getSessionFactory();
	Session session=sessionfactory.openSession();
	insert(session);
	select(session);
	
}

private static void select(Session session) {
	car cr=session.find(car.class,new carId(1,"fvgbhj89"));
	System.out.println(cr);
}

private static void insert(Session session) {
	session.beginTransaction();
	car c=new car(new carId(2,"fvgbhj89"),"Maruthi",678);
	session.persist(c);
	session.getTransaction().commit();
}
}
