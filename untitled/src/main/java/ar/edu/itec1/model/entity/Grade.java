package ar.edu.itec1.model.entity;

import java.util.Objects;


public class Grade { //Nota

    private Double value;

    private StudentEnrollment studentEnrollment;

    private Exam exam;

    public Grade(Double value, StudentEnrollment studentEnrollment, Exam exam) {
        if (value == null) {
            throw new IllegalArgumentException("La nota no puede ser null");
        }
        if (studentEnrollment == null) {
            throw new IllegalArgumentException("La inscripción del alumno no puede ser null");
        }
        if (exam == null) {
            throw new IllegalArgumentException("El examen no puede ser null");
        }
        this.value = value;
        this.studentEnrollment = studentEnrollment;
        this.exam = exam;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        if (value == null) {
            throw new IllegalArgumentException("La nota no puede ser null");
        }
        this.value = value;
    }

    public StudentEnrollment getStudentEnrollment() {
        return studentEnrollment;
    }

    public void setStudentEnrollment(StudentEnrollment studentEnrollment) {
        if (studentEnrollment == null) {
            throw new IllegalArgumentException("La inscripción del alumno no puede ser null");
        }
        this.studentEnrollment = studentEnrollment;
    }

    public Exam getExam() {
        return exam;
    }

    public void setExam(Exam exam) {
        if (exam == null) {
            throw new IllegalArgumentException("El examen no puede ser null");
        }
        this.exam = exam;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Grade)) return false;
        Grade grade = (Grade) o;
        return Objects.equals(studentEnrollment, grade.studentEnrollment) && Objects.equals(exam, grade.exam);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentEnrollment, exam);
    }

    @Override
    public String toString() {
        return value + " - " + exam;
    }
}
