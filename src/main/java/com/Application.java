package com;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.model.student;

public class Application {
	public static void main(String args[])
	{
    SessionFactory sessionfactory=hibUtil.getSessionFactory();
    Session session=sessionfactory.openSession();
    student student=new student("Varsha",95);
    session.beginTransaction();
    session.persist(student);
    session.getTransaction().commit();
}
}
