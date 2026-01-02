package com.mining.entity;

import javax.persistence.*;

@Entity
@Table(name = "worker")
public class Worker {

    @Id
    private int workerId;

    @Column(nullable = false)
    private int mineId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String role;

    private String phone;

    public Worker() {}

    public Worker(int workerId, int mineId, String name,
                  String role, String phone) {
        this.workerId = workerId;
        this.mineId = mineId;
        this.name = name;
        this.role = role;
        this.phone = phone;
    }

    public int getWorkerId() { return workerId; }
    public int getMineId() { return mineId; }
}
