package com.mapping;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.hibUtil;
import com.model.Course;
import com.model.Trainee;

public class ManyToMany {

    public static void main(String[] args) {

        SessionFactory sessionFactory = hibUtil.getSessionFactory();
        Session session = sessionFactory.openSession();
        session.beginTransaction();

        // Trainees
        Trainee t1 = new Trainee("Ramya");
        Trainee t2 = new Trainee("Pranathi");
        Trainee t3 = new Trainee("Varsha");

        // Courses
        Course c1 = new Course("JFS");
        Course c2 = new Course("Linux");
        Course c3 = new Course("Web Dev");

        // Course lists
        List<Course> courses1 = new ArrayList<>();
        courses1.add(c1);
        courses1.add(c2);

        List<Course> courses2 = new ArrayList<>();
        courses2.add(c3);

        // Set relationships (OWNING SIDE)
        t1.setCourses(courses1);
        t2.setCourses(courses1);
        t3.setCourses(courses2);

        // Persist trainees (courses saved via cascade)
        session.persist(t1);
        session.persist(t2);
        session.persist(t3);

        session.getTransaction().commit();
        session.close();
        sessionFactory.close();

        System.out.println("Many-to-Many mapping saved successfully");
    }
}