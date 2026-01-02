package com.mining.dao;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mining.entity.MineSite;
import com.mining.util.HibernateUtil;

public class MineSiteDao {

    public void registerMineSite(Scanner sc) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        System.out.print("Mine ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (session.get(MineSite.class, id) != null) {
            System.out.println("Mine already exists!");
            session.close();
            return;
        }

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Location: ");
        String location = sc.nextLine();

        System.out.print("Status: ");
        String status = sc.nextLine();

        MineSite mine = new MineSite(id, name, location, status);

        Transaction tx = session.beginTransaction();
        session.save(mine);
        tx.commit();

        session.close();
        System.out.println("Mine Site Registered Successfully.");
    }

    public void updateMineStatus(Scanner sc) {

        Session session = HibernateUtil
                .getSessionFactory()
                .openSession();

        System.out.print("Mine ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        MineSite mine = session.get(MineSite.class, id);

        if (mine == null) {
            System.out.println("Mine not found!");
            session.close();
            return;
        }

        System.out.print("New Status: ");
        String status = sc.nextLine();

        Transaction tx = session.beginTransaction();
        mine.setStatus(status);
        tx.commit();

        session.close();
        System.out.println("Mine Status Updated.");
    }
}
