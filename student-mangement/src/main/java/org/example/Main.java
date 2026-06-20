package org.example;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class Main {

    public static void main(String[] args) {

        Session session =
                HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Student s1 = new Student(
                101,
                "Bhanu Charan",
                "bhanu@gmail.com",
                "CSE",
                20
        );

        //read
        Student s = session.get(Student.class, 101);
        System.out.println(s.getStudentName());

        //update
        s.setAge(21);

        tx.commit();
        session.persist(s1);
        tx.commit();
        session.close();

        System.out.println("Student inserted successfully");
    }
}
