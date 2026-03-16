
package com.example.hql;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class HQLExample {

    public static void main(String[] args) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(new Student("Ali",22,85));
        session.save(new Student("Rahul",21,75));
        session.save(new Student("John",23,90));
        session.save(new Student("Sara",20,88));

        tx.commit();

        // Sorting
        Query<Student> sortQuery =
            session.createQuery("FROM Student ORDER BY marks DESC", Student.class);
        List<Student> sorted = sortQuery.list();
        System.out.println("Sorted Students:");
        sorted.forEach(s -> System.out.println(s.getName()+" "+s.getMarks()));

        // Pagination
        Query<Student> pageQuery =
            session.createQuery("FROM Student", Student.class);
        pageQuery.setFirstResult(0);
        pageQuery.setMaxResults(2);

        List<Student> page = pageQuery.list();
        System.out.println("Pagination:");
        page.forEach(s -> System.out.println(s.getName()));

        // Aggregate
        Query avgQuery =
            session.createQuery("SELECT avg(marks) FROM Student");
        Double avg = (Double) avgQuery.uniqueResult();
        System.out.println("Average Marks: "+avg);

        session.close();
    }
}
