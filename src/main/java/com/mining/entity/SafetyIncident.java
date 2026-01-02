package com.mining.entity;

import javax.persistence.*;

@Entity
@Table(name = "safety_incident")
public class SafetyIncident {

    @Id
    private int incidentId;

    @Column(nullable = false)
    private int mineId;

    private Integer equipmentId; // nullable
    private Integer workerId;    // nullable

    @Column(nullable = false)
    private String incidentDate;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private int severity; // 1..5

    private double cost;

    @Column(nullable = false)
    private String status; // OPEN / CLOSED

    public SafetyIncident() {}

    public SafetyIncident(int incidentId, int mineId, Integer equipmentId,
                          Integer workerId, String incidentDate,
                          String type, int severity, double cost,
                          String status) {
        this.incidentId = incidentId;
        this.mineId = mineId;
        this.equipmentId = equipmentId;
        this.workerId = workerId;
        this.incidentDate = incidentDate;
        this.type = type;
        this.severity = severity;
        this.cost = cost;
        this.status = status;
    }

    public int getSeverity() { return severity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
