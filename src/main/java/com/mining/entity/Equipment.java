package com.mining.entity;

import javax.persistence.*;

@Entity
@Table(name = "equipment")
public class Equipment {

    @Id
    private int equipmentId;

    @Column(nullable = false)
    private int mineId;

    @Column(nullable = false)
    private String name;

    private String type;

    @Column(nullable = false)
    private String status; // WORKING / MAINTENANCE / BROKEN

    private String purchaseDate;

    public Equipment() {}

    public Equipment(int equipmentId, int mineId, String name, String type,
                     String status, String purchaseDate) {
        this.equipmentId = equipmentId;
        this.mineId = mineId;
        this.name = name;
        this.type = type;
        this.status = status;
        this.purchaseDate = purchaseDate;
    }

    public int getEquipmentId() { return equipmentId; }
    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }
    public String getStatus() { return status; }
}
