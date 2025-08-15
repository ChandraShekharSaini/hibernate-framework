package com.springcoreWithXml;

import com.springcoreWithXml.bean.Employe;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args) {

        Employe employe = new Employe();

//       employe.setId(2);
        employe.setName("Lulu ji");
        employe.setEmail("lulu@gmail.com");


        Configuration configuration = new Configuration();

        configuration.configure("hibernate.cfg.xml");


        SessionFactory sessionFactory = configuration.buildSessionFactory();
        System.out.println(sessionFactory);

        Session openSession = sessionFactory.openSession();

        Transaction beginTransaction = openSession.beginTransaction();

        openSession.persist(employe);

        beginTransaction.commit();


    }
}