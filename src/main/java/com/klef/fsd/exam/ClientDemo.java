package com.klef.fsd.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo
{

public static void main(String[] args)
{

Session session = HibernateUtil.getSessionFactory().openSession();

Transaction tx = session.beginTransaction();

Client c = new Client();

c.setName("Rahul");
c.setStatus("Admitted");
c.setDate(new Date());

session.save(c);

tx.commit();

session.close();

System.out.println("Client Record Inserted Successfully");

}

}