package ar.edu.itec1.model.entity;

import java.util.ArrayList;
import java.util.List;



public class Subject { //Materia
    private Long id;
    
    private String name;
    private Integer year;
    private Integer Quadrimester;

    private StudyPlan studyPlan;

    private List<Subject> correlativas = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getQuadrimester() {
        return Quadrimester;
    }

    public void setQuadrimester(Integer Quadrimester) {
        this.Quadrimester = Quadrimester;
    }

    public StudyPlan getStudyPlan() {
        return studyPlan;
    }

    public void setStudyPlan(StudyPlan studyPlan) {
        this.studyPlan = studyPlan;
    }

    public List<Subject> getCorrelativas() {
        return correlativas;
    }

    public void setCorrelativas(List<Subject> correlativas) {
        this.correlativas = correlativas;
    }
}
