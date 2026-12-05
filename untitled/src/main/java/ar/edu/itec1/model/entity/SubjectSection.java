package ar.edu.itec1.model.entity;

import java.util.ArrayList;
import java.util.List;



public class SubjectSection { //ComisionMateria
    private Long id;

    // --- Relaciones (Atributos asociativos) ---

    private Subject subject;

    private Professor professor;

    private Quadrimester quadrimester;

    private List<StudentEnrollment> enrolledStudents = new ArrayList<>();

    private List<Exam> exams = new ArrayList<>();

    private List<ClassSchedule> schedules = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Quadrimester getQuadrimester() {
        return quadrimester;
    }

    public void setQuadrimester(Quadrimester quadrimester) {
        this.quadrimester = quadrimester;
    }

    public List<StudentEnrollment> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<StudentEnrollment> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public List<Exam> getExams() {
        return exams;
    }

    public void setExams(List<Exam> exams) {
        this.exams = exams;
    }

    public List<ClassSchedule> getSchedules() {
        return schedules;
    }

    public void setSchedules(List<ClassSchedule> schedules) {
        this.schedules = schedules;
    }
}
