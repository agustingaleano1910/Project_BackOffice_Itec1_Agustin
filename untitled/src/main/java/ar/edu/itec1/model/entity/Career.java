package ar.edu.itec1.model.entity;

import java.util.ArrayList;
import java.util.List;


  
public class Career { //Carrera
    private Long id;

    private String name;

    private List<StudyPlan> studyPlan = new ArrayList<>();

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

    public List<StudyPlan> getStudyPlan() {
        return studyPlan;
    }

    public void setStudyPlan(List<StudyPlan> studyPlan) {
        this.studyPlan = studyPlan;
    }
}
