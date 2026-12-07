package ar.edu.itec1.model.entity;

import java.time.LocalDate;
import java.util.Objects;


public class Attendance { //Asistencia

    private LocalDate date;
    private Boolean present;

    private StudentEnrollment studentEnrollment;

    private ClassSchedule classSchedule;

    public Attendance(LocalDate date, Boolean present, StudentEnrollment studentEnrollment, ClassSchedule classSchedule) {
        if (date == null) {
            throw new IllegalArgumentException("La fecha de asistencia no puede ser null");
        }
        if (studentEnrollment == null) {
            throw new IllegalArgumentException("La inscripción del alumno no puede ser null");
        }
        this.date = date;
        this.present = present;
        this.studentEnrollment = studentEnrollment;
        this.classSchedule = classSchedule;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("La fecha de asistencia no puede ser null");
        }
        this.date = date;
    }

    public Boolean getPresent() {
        return present;
    }

    public void setPresent(Boolean present) {
        this.present = present;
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

    public ClassSchedule getClassSchedule() {
        return classSchedule;
    }

    public void setClassSchedule(ClassSchedule classSchedule) {
        this.classSchedule = classSchedule;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Attendance)) return false;
        Attendance that = (Attendance) o;
        return Objects.equals(date, that.date)
                && Objects.equals(studentEnrollment, that.studentEnrollment)
                && Objects.equals(classSchedule, that.classSchedule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, studentEnrollment, classSchedule);
    }

    @Override
    public String toString() {
        return date + " - " + (Boolean.TRUE.equals(present) ? "Presente" : "Ausente");
    }
}
