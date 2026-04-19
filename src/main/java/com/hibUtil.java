package com;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.model.Course;
import com.model.Order;
import com.model.Passport;
import com.model.Person;
import com.model.Trainee;
import com.model.User;
import com.model.car;

import com.model.student;

public class hibUtil {
	private static SessionFactory sessionfactory=null;
	public static SessionFactory getSessionFactory()
{
	if(sessionfactory==null)
	{
		Configuration cfg=new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(student.class);
		cfg.addAnnotatedClass(car.class);
		cfg.addAnnotatedClass(User.class);
		cfg.addAnnotatedClass(Passport.class);
		cfg.addAnnotatedClass(Order.class);
		cfg.addAnnotatedClass(Person.class);
		cfg.addAnnotatedClass(Trainee.class);
		cfg.addAnnotatedClass(Course.class);
		sessionfactory=cfg.buildSessionFactory();
		return sessionfactory;
	}
	return sessionfactory;
	}
}
