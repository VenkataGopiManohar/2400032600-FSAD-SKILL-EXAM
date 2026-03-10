package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration()
                .configure()
                .addAnnotatedClass(Library.class);

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        try {

            Transaction tx = session.beginTransaction();

            Library lib = new Library();
            lib.setName("Spring Boot Guide");
            lib.setDescription("Comprehensive book on Spring Boot");
            lib.setDate(new Date());
            lib.setStatus("Available");

            session.save(lib);

            tx.commit();

            System.out.println("Record Inserted with ID: " + lib.getId());

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            session.close();
            factory.close();
        }
    }
}