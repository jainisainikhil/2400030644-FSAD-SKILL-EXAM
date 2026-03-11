package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Course.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        session.beginTransaction();

        Course c = new Course();
        c.setName("Java Programming");
        c.setDescription("Core Java Course");
        c.setDate("2026-03-11");
        c.setStatus("Active");

        session.save(c);

        session.getTransaction().commit();

        System.out.println("Course inserted successfully");

        session.close();
        factory.close();
    }
}