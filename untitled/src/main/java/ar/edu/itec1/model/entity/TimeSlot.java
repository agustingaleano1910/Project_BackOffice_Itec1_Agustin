package ar.edu.itec1.model.entity;

import java.time.LocalTime;
import java.util.Objects;

public class TimeSlot { //ModuloHorario

    private Integer number;
    private LocalTime startTime;
    private LocalTime endTime;

    public TimeSlot(Integer number, LocalTime startTime, LocalTime endTime) {
        if (number == null) {
            throw new IllegalArgumentException("El número de módulo no puede ser null");
        }
        this.number = number;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        if (number == null) {
            throw new IllegalArgumentException("El número de módulo no puede ser null");
        }
        this.number = number;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public boolean overlaps(TimeSlot other) {
        if (other == null || startTime == null || endTime == null
                || other.startTime == null || other.endTime == null) {
            return false;
        }
        return startTime.isBefore(other.endTime) && other.startTime.isBefore(endTime);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TimeSlot)) return false;
        TimeSlot timeSlot = (TimeSlot) o;
        return Objects.equals(number, timeSlot.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }

    @Override
    public String toString() {
        return "Módulo " + number + " (" + startTime + " - " + endTime + ")";
    }
}
