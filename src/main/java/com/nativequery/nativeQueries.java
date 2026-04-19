package com.nativequery;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.NativeQuery;

import com.hibUtil;
import com.model.student;

public class nativeQueries {
	public static void main(String args[])
	{
		hibUtil hbu=new hibUtil();
		SessionFactory sessionfactory=hbu.getSessionFactory();
		Session session=sessionfactory.openSession();
		NativeQuery<student> query =
	            session.createNativeQuery("select * from student", student.class);
		List<student> li=query.list();
		System.out.println(li);
		session.beginTransaction();
		MutationQuery query1=session.createNativeMutationQuery("update student set marks=?  where studentId=?");
		query1.setParameter(1,200);
		query1.setParameter(2,3);
		query1.executeUpdate();
		session.getTransaction().commit();
		
		session.beginTransaction();
		MutationQuery query2=session.createNativeMutationQuery("Delete from student  where studentId=?");
		//query2.setParameter(1,200);
		query2.setParameter(1,3);
		query2.executeUpdate();
		session.getTransaction().commit();
		session.close();
        sessionfactory.close();

		
		
	}

}
