package ar.edu.itec1.model.entity;

import java.time.LocalDate;
import java.util.Objects;

public class StudyPlan { //PlanEstudio

    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private Career career;

    public StudyPlan(String name, LocalDate startDate, LocalDate endDate, Career career) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del plan no puede ser nulo o vacío");
        }
        if (career == null) {
            throw new IllegalArgumentException("La carrera no puede ser null");
        }
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.career = career;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre del plan no puede ser nulo o vacío");
        }
        this.name = name;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Career getCareer() {
        return career;
    }

    public void setCareer(Career career) {
        if (career == null) {
            throw new IllegalArgumentException("La carrera no puede ser null");
        }
        this.career = career;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StudyPlan)) return false;
        StudyPlan studyPlan = (StudyPlan) o;
        return Objects.equals(name, studyPlan.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name + " (" + career + ")";
    }
}
