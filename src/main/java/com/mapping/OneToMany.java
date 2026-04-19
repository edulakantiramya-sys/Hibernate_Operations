package com.mapping;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibUtil;
import com.model.Order;
import com.model.Person;

public class OneToMany {

    public static void main(String[] args) {

        SessionFactory factory = hibUtil.getSessionFactory();
        Session session = factory.openSession();
        extracted(factory, session);
        session.beginTransaction();
        Person person1=session.find(Person.class, 1);
        person1.setName("tyui");
        List<Order>li=person1.getOrders();
        Order order=li.get(0);
        order.setProductName("Realme");
        session.merge(person1);
        session.getTransaction().commit();
       // System.out.println(person1);
        
    }

	private static void extracted(SessionFactory factory, Session session) {
		Transaction tx = session.beginTransaction();

        // parent
        Person person = new Person("Ramya", "567890");

        // children
        Order o1 = new Order("Redmi", 1);
        Order o2 = new Order("Samsung", 2);

        // link child → parent
        o1.setPerson(person);
        o2.setPerson(person);

        // link parent → children
        person.setOrders(List.of(o1, o2));

        // save parent (orders saved via cascade)
        session.persist(person);

        tx.commit();
        
	}
}