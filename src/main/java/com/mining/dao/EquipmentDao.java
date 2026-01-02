package com.mining.dao;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mining.entity.Equipment;
import com.mining.entity.MineSite;
import com.mining.util.HibernateUtil;

public class EquipmentDao {

    public void registerEquipment(Scanner sc) {

    	Session session = HibernateUtil.getSessionFactory().openSession();


        System.out.print("Equipment ID: ");
        int eid = sc.nextInt();
        System.out.print("Mine ID: ");
        int mid = sc.nextInt(); sc.nextLine();

        if (session.get(MineSite.class, mid) == null) {
            System.out.println("Mine not found!");
            session.close();
            return;
        }

        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Type: ");
        String type = sc.nextLine();
        System.out.print("Status: ");
        String status = sc.nextLine();
        System.out.print("Purchase Date: ");
        String date = sc.nextLine();

        Equipment e = new Equipment(eid, mid, name, type, status, date);

        Transaction tx = session.beginTransaction();
        session.save(e);
        tx.commit();
        session.close();

        System.out.println("Equipment Registered.");
    }

    public void transferEquipment(Scanner sc) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.print("Equipment ID: ");
        int eid = sc.nextInt();
        System.out.print("New Mine ID: ");
        int mid = sc.nextInt();

        Equipment e = session.get(Equipment.class, eid);
        MineSite m = session.get(MineSite.class, mid);

        if (e == null || m == null) {
            System.out.println("Invalid IDs.");
            session.close();
            return;
        }

        Transaction tx = session.beginTransaction();
        e.setMineId(mid);
        tx.commit();
        session.close();

        System.out.println("Equipment Transferred.");
    }
}
