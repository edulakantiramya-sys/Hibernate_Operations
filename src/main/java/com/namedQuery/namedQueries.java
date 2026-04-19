 package com.namedQuery;
 import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.hibUtil;
import com.model.student;

public class namedQueries {
   public static void main(String[] args)
   {
	   hibUtil hib=new hibUtil();
	   SessionFactory sessionfactory=hib.getSessionFactory();
	   Session session=sessionfactory.openSession();
	   Query<student>q= session.createNamedQuery("allstudents",student.class);
	   List<student>li=q.list();
	   System.out.println(li);
	   updatenamedquery(session);
   }

private static void updatenamedquery(Session session) {
	session.beginTransaction();
	   MutationQuery q1=session.createNamedMutationQuery("updatestudents");
	   q1.setParameter(1,300);
	   q1.setParameter(2, 1);
	   q1.executeUpdate();
	   session.getTransaction().commit();
}
}
