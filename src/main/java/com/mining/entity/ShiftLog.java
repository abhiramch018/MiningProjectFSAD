package com.mining.entity;

import javax.persistence.*;

@Entity
@Table(name = "shift_log")
public class ShiftLog {

    @Id
    private int shiftId;

    @Column(nullable = false)
    private int mineId;

    @Column(nullable = false)
    private String shiftDate;

    @Column(nullable = false)
    private String shiftType; // DAY / NIGHT

    @Column(nullable = false)
    private int supervisorId;

    public ShiftLog() {}

    public ShiftLog(int shiftId, int mineId, String shiftDate,
                    String shiftType, int supervisorId) {
        this.shiftId = shiftId;
        this.mineId = mineId;
        this.shiftDate = shiftDate;
        this.shiftType = shiftType;
        this.supervisorId = supervisorId;
    }

    public int getShiftId() { return shiftId; }
}
