package ar.edu.itec1.model.entity;

import ar.edu.itec1.model.enums.CourseStatus;

import java.util.Objects;


public class StudentEnrollment { //AlumnoInscripto

    private Double finalGrade;

    private CourseStatus finalState; // REGULAR, APROBADO, RECURSA

    private StudentCareer studentCareer;

    private SubjectSection subjectSection;

    public StudentEnrollment(Double finalGrade, CourseStatus finalState, StudentCareer studentCareer, SubjectSection subjectSection) {
        if (studentCareer == null) {
            throw new IllegalArgumentException("La carrera del alumno no puede ser null");
        }
        if (subjectSection == null) {
            throw new IllegalArgumentException("La comisión no puede ser null");
        }
        this.finalGrade = finalGrade;
        this.finalState = finalState;
        this.studentCareer = studentCareer;
        this.subjectSection = subjectSection;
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
        if (studentCareer == null) {
            throw new IllegalArgumentException("La carrera del alumno no puede ser null");
        }
        this.studentCareer = studentCareer;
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
        if (!(o instanceof StudentEnrollment)) return false;
        StudentEnrollment that = (StudentEnrollment) o;
        return Objects.equals(studentCareer, that.studentCareer)
                && Objects.equals(subjectSection, that.subjectSection);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentCareer, subjectSection);
    }

    @Override
    public String toString() {
        return studentCareer + " - " + subjectSection;
    }
}
