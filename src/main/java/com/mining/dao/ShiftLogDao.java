package com.mining.dao;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.Transaction;

import com.mining.entity.ShiftLog;
import com.mining.entity.Worker;
import com.mining.util.HibernateUtil;

public class ShiftLogDao {

    public void createShift(Scanner sc) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        System.out.print("Shift ID: ");
        int sid = sc.nextInt();
        System.out.print("Mine ID: ");
        int mid = sc.nextInt();
        System.out.print("Supervisor ID: ");
        int sup = sc.nextInt(); sc.nextLine();

        if (session.get(Worker.class, sup) == null) {
            System.out.println("Supervisor not found!");
            session.close();
            return;
        }

        System.out.print("Date: ");
        String date = sc.nextLine();
        System.out.print("Shift Type: ");
        String type = sc.nextLine();

        ShiftLog log = new ShiftLog(sid, mid, date, type, sup);

        Transaction tx = session.beginTransaction();
        session.save(log);
        tx.commit();
        session.close();

        System.out.println("Shift Log Created.");
    }
}
