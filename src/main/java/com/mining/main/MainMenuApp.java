package com.mining.main;

import java.util.Scanner;

import com.mining.dao.*;

public class MainMenuApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        MineSiteDao mineDao = new MineSiteDao();
        EquipmentDao equipmentDao = new EquipmentDao();
        WorkerDao workerDao = new WorkerDao();
        ShiftLogDao shiftDao = new ShiftLogDao();
        ProductionLogDao productionDao = new ProductionLogDao();
        EquipmentUsageDao usageDao = new EquipmentUsageDao();
        SafetyIncidentDao incidentDao = new SafetyIncidentDao();

        while (true) {
            System.out.println("\n====== MineOps Lite ======");
            System.out.println("1. Register Mine Site");
            System.out.println("2. Update Mine Status");
            System.out.println("3. Register Equipment");
            System.out.println("4. Transfer Equipment");
            System.out.println("5. Register Worker");
            System.out.println("6. Create Shift Log");
            System.out.println("7. Record Production");
            System.out.println("8. Record Equipment Usage");
            System.out.println("9. Report Safety Incident");
            System.out.println("10. Close Safety Incident");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    mineDao.registerMineSite(sc);
                    break;

                case 2:
                    mineDao.updateMineStatus(sc);
                    break;

                case 3:
                    equipmentDao.registerEquipment(sc);
                    break;

                case 4:
                    equipmentDao.transferEquipment(sc);
                    break;

                case 5:
                    workerDao.registerWorker(sc);
                    break;

                case 6:
                    shiftDao.createShift(sc);
                    break;

                case 7:
                    productionDao.recordProduction(sc);
                    break;

                case 8:
                    usageDao.recordUsage(sc);
                    break;

                case 9:
                    incidentDao.reportIncident(sc);
                    break;

                case 10:
                    incidentDao.closeIncident(sc);
                    break;

                case 0:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
