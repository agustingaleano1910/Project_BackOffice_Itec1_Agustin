package ar.edu.itec1.model.entity;

import ar.edu.itec1.model.enums.EvaluationType;

import java.time.LocalDate;
import java.util.Objects;


public class Exam { //Examen

    private LocalDate date;

    private EvaluationType type; // TP, PARCIAL, RECUPERATORIO, FINAL

    private SubjectSection subjectSection;

    public Exam(LocalDate date, EvaluationType type, SubjectSection subjectSection) {
        if (date == null) {
            throw new IllegalArgumentException("La fecha del examen no puede ser null");
        }
        if (type == null) {
            throw new IllegalArgumentException("El tipo de examen no puede ser null");
        }
        if (subjectSection == null) {
            throw new IllegalArgumentException("La comisión no puede ser null");
        }
        this.date = date;
        this.type = type;
        this.subjectSection = subjectSection;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("La fecha del examen no puede ser null");
        }
        this.date = date;
    }

    public EvaluationType getType() {
        return type;
    }

    public void setType(EvaluationType type) {
        if (type == null) {
            throw new IllegalArgumentException("El tipo de examen no puede ser null");
        }
        this.type = type;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Exam)) return false;
        Exam exam = (Exam) o;
        return Objects.equals(date, exam.date) && Objects.equals(type, exam.type)
                && Objects.equals(subjectSection, exam.subjectSection);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, type, subjectSection);
    }

    @Override
    public String toString() {
        return type + " " + date + " - " + subjectSection;
    }
}
