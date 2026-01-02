package com.mining.entity;

import javax.persistence.*;

@Entity
@Table(name = "mine_site")
public class MineSite {

    @Id
    private int mineId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    private String status; // ACTIVE / INACTIVE

    public MineSite() {}

    public MineSite(int mineId, String name, String location, String status) {
        this.mineId = mineId;
        this.name = name;
        this.location = location;
        this.status = status;
    }

    public int getMineId() { return mineId; }
    public void setMineId(int mineId) { this.mineId = mineId; }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }
}
