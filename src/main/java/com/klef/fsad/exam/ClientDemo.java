package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // Insert Record
        Movie m = new Movie();
        m.setId(1);
        m.setName("RRR");
        m.setDate("2022");
        m.setStatus("Hit");

        session.save(m);

        // HQL Update using positional parameters
        String hql = "update Movie set name=?1, status=?2 where id=?3";
        Query q = session.createQuery(hql);
        q.setParameter(1, "Bahubali");
        q.setParameter(2, "Blockbuster");
        q.setParameter(3, 1);

        q.executeUpdate();

        tx.commit();
        session.close();
        sf.close();

        System.out.println("Record Inserted and Updated Successfully");
    }
}