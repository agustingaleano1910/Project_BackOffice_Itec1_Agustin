package ar.edu.itec1.model.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Subject { //Materia

    private String name;
    private Integer year;
    private Integer quadrimester;
    private StudyPlan studyPlan;
    private List<Subject> correlatives = new ArrayList<>();

    public Subject(String name, Integer year, Integer quadrimester, StudyPlan studyPlan) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre de la materia no puede ser nulo o vacío");
        }
        this.name = name;
        this.year = year;
        this.quadrimester = quadrimester;
        this.studyPlan = studyPlan;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre de la materia no puede ser nulo o vacío");
        }
        this.name = name;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getQuadrimester() {
        return quadrimester;
    }

    public void setQuadrimester(Integer quadrimester) {
        this.quadrimester = quadrimester;
    }

    public StudyPlan getStudyPlan() {
        return studyPlan;
    }

    public void setStudyPlan(StudyPlan studyPlan) {
        this.studyPlan = studyPlan;
    }

    public List<Subject> getCorrelatives() {
        return correlatives;
    }

    public void setCorrelatives(List<Subject> correlatives) {
        this.correlatives = correlatives;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Subject)) return false;
        Subject subject = (Subject) o;
        return Objects.equals(name, subject.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}
