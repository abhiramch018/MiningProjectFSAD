package com.mining.dao;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mining.entity.MineSite;
import com.mining.entity.Worker;
import com.mining.util.HibernateUtil;

public class WorkerDao {

    public void registerWorker(Scanner sc) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.print("Worker ID: ");
        int wid = sc.nextInt();
        System.out.print("Mine ID: ");
        int mid = sc.nextInt(); sc.nextLine();

        if (session.get(MineSite.class, mid) == null) {
            System.out.println("Mine not found!");
            session.close();
            return;
        }

        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Role: ");
        String role = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();

        Worker w = new Worker(wid, mid, name, role, phone);

        Transaction tx = session.beginTransaction();
        session.save(w);
        tx.commit();
        session.close();

        System.out.println("Worker Registered.");
    }
}
