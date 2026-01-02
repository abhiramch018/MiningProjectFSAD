package com.mining.dao;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mining.entity.ProductionLog;
import com.mining.util.HibernateUtil;

public class ProductionLogDao {

    public void recordProduction(Scanner sc) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.print("Production ID: ");
        int pid = sc.nextInt();
        System.out.print("Mine ID: ");
        int mid = sc.nextInt(); sc.nextLine();

        System.out.print("Date: ");
        String date = sc.nextLine();
        System.out.print("Tonnes: ");
        double tonnes = sc.nextDouble();
        System.out.print("Grade: ");
        double grade = sc.nextDouble();

        ProductionLog p = new ProductionLog(pid, mid, null, date, tonnes, grade);

        Transaction tx = session.beginTransaction();
        session.save(p);
        tx.commit();
        session.close();

        System.out.println("Production Recorded.");
    }
}
