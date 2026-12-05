package ar.edu.itec1.model.entity;

import ar.edu.itec.backoffice.model.enums.CourseStatus;

import java.util.ArrayList;
import java.util.List;


public class StudentEnrollment { //AlumnoInscripto
    private Long id;
    
    private Double finalGrade;
    
    private CourseStatus finalState; // REGULAR, APROBADO, RECURSA

    private StudentCareer studentCareer;

    private SubjectSection subjectSection;

    private List<Grade> grades = new ArrayList<>();

    private List<Attendance> attendances = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getFinalGrade() {
        return finalGrade;
    }

    public void setFinalGrade(Double finalGrade) {
        this.finalGrade = finalGrade;
    }

    public CourseStatus getFinalState() {
        return finalState;
    }

    public void setFinalState(CourseStatus finalState) {
        this.finalState = finalState;
    }

    public StudentCareer getStudentCareer() {
        return studentCareer;
    }

    public void setStudentCareer(StudentCareer studentCareer) {
        this.studentCareer = studentCareer;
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

    public List<Attendance> getAttendances() {
        return attendances;
    }

    public void setAttendances(List<Attendance> attendances) {
        this.attendances = attendances;
    }
}
