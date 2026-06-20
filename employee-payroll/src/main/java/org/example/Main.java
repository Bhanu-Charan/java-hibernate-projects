package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Employee emp = new Employee(
                3,
                "alice",
                "Marketing",
                40000,
                LocalDate.of(2024, 2, 1)
        );

        Employee emp2=new Employee(
                4,
                "Bob",
                "HR",
                50000,
                LocalDate.of(2023,1,2)
        );

        session.persist(emp);
        session.persist(emp2);

        tx.commit();
        session.close();

        System.out.println("Employee inserted successfully");
    }
}