package ar.edu.itec1.model.entity;


import ar.edu.itec.backoffice.model.enums.DayOfWeek;

import java.util.ArrayList;
import java.util.List;


public class ClassSchedule { //HorarioClase
    private Long id;

    // --- Relaciones y Enums (Atributos asociativos) ---

    private DayOfWeek dayOfWeek;

    private SubjectSection subjectSection;

    private List<TimeSlot> timeSlots = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(DayOfWeek dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public SubjectSection getSubjectSection() {
        return subjectSection;
    }

    public void setSubjectSection(SubjectSection subjectSection) {
        this.subjectSection = subjectSection;
    }

    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    public void setTimeSlots(List<TimeSlot> timeSlots) {
        this.timeSlots = timeSlots;
    }
}
