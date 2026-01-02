package com.mining.dao;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mining.entity.SafetyIncident;
import com.mining.util.HibernateUtil;

public class SafetyIncidentDao {

    public void reportIncident(Scanner sc) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.print("Incident ID: ");
        int id = sc.nextInt();
        System.out.print("Mine ID: ");
        int mid = sc.nextInt(); sc.nextLine();

        System.out.print("Date: ");
        String date = sc.nextLine();
        System.out.print("Type: ");
        String type = sc.nextLine();
        System.out.print("Severity (1-5): ");
        int sev = sc.nextInt();
        System.out.print("Cost: ");
        double cost = sc.nextDouble();

        SafetyIncident s =
                new SafetyIncident(id, mid, null, null, date, type, sev, cost, "OPEN");

        Transaction tx = session.beginTransaction();
        session.save(s);
        tx.commit();
        session.close();

        System.out.println("Incident Reported.");
    }

    public void closeIncident(Scanner sc) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.print("Incident ID: ");
        int id = sc.nextInt();

        SafetyIncident s = session.get(SafetyIncident.class, id);
        if (s == null || "CLOSED".equals(s.getStatus())) {
            System.out.println("Invalid Incident!");
            session.close();
            return;
        }

        Transaction tx = session.beginTransaction();
        s.setStatus("CLOSED");
        tx.commit();
        session.close();

        System.out.println("Incident Closed.");
    }
}
