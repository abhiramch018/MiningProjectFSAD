package com.mining.dao;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mining.entity.Equipment;
import com.mining.entity.EquipmentUsage;
import com.mining.util.HibernateUtil;

public class EquipmentUsageDao {

    public void recordUsage(Scanner sc) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.print("Usage ID: ");
        int uid = sc.nextInt();
        System.out.print("Mine ID: ");
        int mid = sc.nextInt();
        System.out.print("Equipment ID: ");
        int eid = sc.nextInt(); sc.nextLine();

        Equipment e = session.get(Equipment.class, eid);
        if (e == null || e.getMineId() != mid) {
            System.out.println("Equipment does not belong to this mine!");
            session.close();
            return;
        }

        System.out.print("Date: ");
        String date = sc.nextLine();
        System.out.print("Running Hours: ");
        double rh = sc.nextDouble(); sc.nextLine();
        System.out.print("Breakdown (Y/N): ");
        String br = sc.nextLine();
        System.out.print("Downtime Hours: ");
        double dh = sc.nextDouble();

        EquipmentUsage u =
                new EquipmentUsage(uid, mid, eid, date, rh, br, dh);

        Transaction tx = session.beginTransaction();
        session.save(u);
        tx.commit();
        session.close();

        System.out.println("Equipment Usage Recorded.");
    }
}
