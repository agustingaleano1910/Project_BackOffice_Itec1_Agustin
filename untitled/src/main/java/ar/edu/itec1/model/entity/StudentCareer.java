package ar.edu.itec1.model.entity;

import java.util.Objects;

public class StudentCareer { //AlumnoCarrera

    private Integer enrollmentYear;

    private Student student;

    private Career career;

    private StudyPlan studyPlan;

    public StudentCareer(Integer enrollmentYear, Student student, Career career) {
        if (student == null) {
            throw new IllegalArgumentException("El alumno no puede ser null");
        }
        if (career == null) {
            throw new IllegalArgumentException("La carrera no puede ser null");
        }
        this.enrollmentYear = enrollmentYear;
        this.student = student;
        this.career = career;
    }

    public Integer getEnrollmentYear() {
        return enrollmentYear;
    }

    public void setEnrollmentYear(Integer enrollmentYear) {
        this.enrollmentYear = enrollmentYear;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("El alumno no puede ser null");
        }
        this.student = student;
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

    public StudyPlan getStudyPlan() {
        return studyPlan;
    }

    public void setStudyPlan(StudyPlan studyPlan) {
        this.studyPlan = studyPlan;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StudentCareer)) return false;
        StudentCareer that = (StudentCareer) o;
        return Objects.equals(student, that.student) && Objects.equals(career, that.career);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student, career);
    }

    @Override
    public String toString() {
        return student.getFullName() + " - " + career.getName();
    }
}
