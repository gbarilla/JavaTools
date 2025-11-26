package model;

import java.time.LocalDateTime;

public class ShiftData {
    private String shiftId;
    private LocalDateTime shiftStart;

    public ShiftData(String shiftId,LocalDateTime shiftStart)
    {
        this.shiftId = shiftId;
        this.shiftStart = shiftStart;
    }
    public String getShiftId() {
        return shiftId;
    }

    public void setShiftId(String shiftId) {
        this.shiftId = shiftId;
    }

    public LocalDateTime getShiftStart() {
        return shiftStart;
    }

    public void setShiftStart(LocalDateTime shiftStart) {
        this.shiftStart = shiftStart;
    }
}
