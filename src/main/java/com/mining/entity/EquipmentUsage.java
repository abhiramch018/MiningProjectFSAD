package com.mining.entity;

import javax.persistence.*;

@Entity
@Table(name = "equipment_usage")
public class EquipmentUsage {

    @Id
    private int usageId;

    @Column(nullable = false)
    private int mineId;

    @Column(nullable = false)
    private int equipmentId;

    @Column(nullable = false)
    private String usageDate;

    private double runningHours;

    @Column(nullable = false)
    private String breakdown; // Y / N

    private double downtimeHours;

    public EquipmentUsage() {}

    public EquipmentUsage(int usageId, int mineId, int equipmentId,
                          String usageDate, double runningHours,
                          String breakdown, double downtimeHours) {
        this.usageId = usageId;
        this.mineId = mineId;
        this.equipmentId = equipmentId;
        this.usageDate = usageDate;
        this.runningHours = runningHours;
        this.breakdown = breakdown;
        this.downtimeHours = downtimeHours;
    }
}
