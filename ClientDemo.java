package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure();
        cfg.addAnnotatedClass(Restaurant.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // INSERT RECORD
        Restaurant r = new Restaurant();
        r.setId(1);
        r.setName("Spicy Hub");
        r.setDate("2026-03-11");
        r.setStatus("Open");
        r.setLocation("Guntur");
        r.setType("Veg");

        session.save(r);

        System.out.println("Record Inserted");

        // HQL UPDATE USING NAMED PARAMETERS
        String hql = "update Restaurant set name=:name, status=:status where id=:id";

        Query q = session.createQuery(hql);

        q.setParameter("name", "Royal Spice");
        q.setParameter("status", "Closed");
        q.setParameter("id", 1);

        int n = q.executeUpdate();

        System.out.println("Records Updated = " + n);

        tx.commit();

        session.close();
        sf.close();
    }
}