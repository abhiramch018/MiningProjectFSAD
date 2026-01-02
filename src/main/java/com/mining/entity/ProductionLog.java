package com.mining.entity;

import javax.persistence.*;

@Entity
@Table(name = "production_log")
public class ProductionLog {

    @Id
    private int prodId;

    @Column(nullable = false)
    private int mineId;

    private Integer shiftId; // optional

    @Column(nullable = false)
    private String logDate;

    @Column(nullable = false)
    private double tonnes;

    @Column(nullable = false)
    private double grade;

    public ProductionLog() {}

    public ProductionLog(int prodId, int mineId, Integer shiftId,
                         String logDate, double tonnes, double grade) {
        this.prodId = prodId;
        this.mineId = mineId;
        this.shiftId = shiftId;
        this.logDate = logDate;
        this.tonnes = tonnes;
        this.grade = grade;
    }

    public double getTonnes() { return tonnes; }
    public double getGrade() { return grade; }
}
