package com.hiber.Hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.hiber.Hibernate.model.Student;

public class App {
    public static void main(String[] args) {

        System.out.println("Project Started.....!");

        // ---------------------------------------------------
        // STEP 1: Load Hibernate configuration file (hibernate.cfg.xml)
        // ---------------------------------------------------
        Configuration cfg = new Configuration();
        cfg.configure();   // reads configuration from XML file

        // ---------------------------------------------------
        // STEP 2: Create SessionFactory (heavy object, created once)
        // ---------------------------------------------------
        SessionFactory factory = cfg.buildSessionFactory();

        // ---------------------------------------------------
        // STEP 3: Create entity object (TRANSIENT state)
        // ---------------------------------------------------
        Student s1 = new Student();
        s1.setID(11);              // setting primary key (avoid manual ID if auto-generated)
        s1.setName("Nityaa");
        s1.setCity("Pune");
        

        // ---------------------------------------------------
        // STEP 4: Get Session (represents DB connection)
        // NOTE: requires hibernate.current_session_context_class=thread
        // ---------------------------------------------------
        Session session = factory.getCurrentSession();

        Transaction txn = null;

        try {

            // ---------------------------------------------------
            // STEP 5: Begin Transaction (required for DB operations)
            // ---------------------------------------------------
            txn = session.beginTransaction();

            // ---------------------------------------------------
            // STEP 6: SAVE DATA (PERSIST ENTITY)
            // Converts TRANSIENT → PERSISTENT state
            // ---------------------------------------------------
            session.persist(s1);

            // ---------------------------------------------------
            // STEP 7: Commit Transaction
            // Flushes data to DB and closes session automatically
            // ---------------------------------------------------
            txn.commit();

        } catch (Exception e) {

            // ---------------------------------------------------
            // STEP 8: Rollback Transaction if error occurs
            // Prevents partial data saving
            // ---------------------------------------------------
            if (txn != null && txn.isActive()) {
                txn.rollback();
            }

            e.printStackTrace();

        } finally {

            // ---------------------------------------------------
            // STEP 9: Close SessionFactory (releases resources)
            // ---------------------------------------------------
            factory.close();
        }

        // NOTE:
        // DO NOT use session after commit when using getCurrentSession()

    }
}