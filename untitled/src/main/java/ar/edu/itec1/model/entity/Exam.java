package ar.edu.itec1.model.entity;

import ar.edu.itec.backoffice.model.enums.EvaluationType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Exam { //Examen
    private Long id;
    
    private LocalDate date;

    private EvaluationType type; // TP, PARCIAL, RECUPERATORIO, FINAL

    private SubjectSection subjectSection;

    private List<Grade> grades = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public EvaluationType getType() {
        return type;
    }

    public void setType(EvaluationType type) {
        this.type = type;
    }

    public SubjectSection getSubjectSection() {
        return subjectSection;
    }

    public void setSubjectSection(SubjectSection subjectSection) {
        this.subjectSection = subjectSection;
    }

    public List<Grade> getGrades() {
        return grades;
    }

    public void setGrades(List<Grade> grades) {
        this.grades = grades;
    }
}
