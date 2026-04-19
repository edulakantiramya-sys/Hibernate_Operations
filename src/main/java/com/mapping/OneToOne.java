package com.mapping;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.hibUtil;
import com.model.Passport;
import com.model.User;

public class OneToOne {

    public static void main(String[] args) {

        SessionFactory sessionFactory = hibUtil.getSessionFactory();
        Session session = sessionFactory.openSession();

        insert(session);
        select(session);
        delete(session);

        session.close();
        sessionFactory.close();
    }

    private static void insert(Session session) {
        Passport p = new Passport("warangal");
        User u = new User("ramya", p);

        session.beginTransaction();
        session.persist(u);   // passport saved via cascade
        session.getTransaction().commit();
    }

    private static void select(Session session) {
        User user = session.find(User.class, 1);
        System.out.println(user);
    }

    private static void delete(Session session) {
        session.beginTransaction();
        User u = session.find(User.class, 1);
        if (u != null) {
            session.remove(u);
        }
        session.getTransaction().commit();
    }
}