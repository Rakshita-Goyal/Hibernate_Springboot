package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;


import org.hibernate.cfg.Configuration;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
       Student s1=new Student();
       s1.setId(2);
       s1.setName("ras");
       s1.setTech("intelliiiii");

       //hey hibernate_save with s1 object
        Configuration config=new Configuration();
        config.addAnnotatedClass(Student.class);
        config.configure("hibernate.cfg.xml");
        SessionFactory factory=config.buildSessionFactory();
        Session session=factory.openSession();

        session.beginTransaction();
        session.persist(s1);
Student s=        session.find(Student.class,2);
        System.out.println(s);

Student s2=session.byId(Student.class).getReference(2);
        System.out.println(s2);
        //to update
        session.merge(s1);
//to delete
        Student s3=session.find(Student.class,2);
        session.remove(s3);

        session.getTransaction().commit();
        session.close();
        factory.close();


        }
    }
