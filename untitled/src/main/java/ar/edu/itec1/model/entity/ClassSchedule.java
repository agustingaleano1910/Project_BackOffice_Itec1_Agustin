package ar.edu.itec1.model.entity;


import ar.edu.itec1.model.enums.DayOfWeek;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class ClassSchedule { //HorarioClase

    // --- Relaciones y Enums (Atributos asociativos) ---

    private DayOfWeek dayOfWeek;

    private SubjectSection subjectSection;

    private List<TimeSlot> timeSlots = new ArrayList<>();

    public ClassSchedule(DayOfWeek dayOfWeek, SubjectSection subjectSection) {
        if (dayOfWeek == null) {
            throw new IllegalArgumentException("El día de la semana no puede ser null");
        }
        if (subjectSection == null) {
            throw new IllegalArgumentException("La comisión no puede ser null");
        }
        this.dayOfWeek = dayOfWeek;
        this.subjectSection = subjectSection;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(DayOfWeek dayOfWeek) {
        if (dayOfWeek == null) {
            throw new IllegalArgumentException("El día de la semana no puede ser null");
        }
        this.dayOfWeek = dayOfWeek;
    }

    public SubjectSection getSubjectSection() {
        return subjectSection;
    }

    public void setSubjectSection(SubjectSection subjectSection) {
        if (subjectSection == null) {
            throw new IllegalArgumentException("La comisión no puede ser null");
        }
        this.subjectSection = subjectSection;
    }

    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    public void setTimeSlots(List<TimeSlot> timeSlots) {
        this.timeSlots = timeSlots;
    }

    public boolean overlaps(ClassSchedule other) {
        if (other == null || dayOfWeek != other.dayOfWeek) {
            return false;
        }
        for (TimeSlot own : timeSlots) {
            for (TimeSlot otherSlot : other.timeSlots) {
                if (own.overlaps(otherSlot)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ClassSchedule)) return false;
        ClassSchedule that = (ClassSchedule) o;
        return Objects.equals(dayOfWeek, that.dayOfWeek) && Objects.equals(subjectSection, that.subjectSection);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dayOfWeek, subjectSection);
    }

    @Override
    public String toString() {
        return dayOfWeek + " - " + subjectSection;
    }
}
