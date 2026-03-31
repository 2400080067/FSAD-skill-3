package com.example.hql;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final String CONFIG_FILE =
            System.getProperty("hibernate.config", "hibernate.cfg.xml");

    private static final SessionFactory sessionFactory =
            new Configuration().configure(CONFIG_FILE).buildSessionFactory();

    public static SessionFactory getSessionFactory(){
        return sessionFactory;
    }
}