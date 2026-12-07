package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.Exam;
import ar.edu.itec1.model.entity.Grade;
import ar.edu.itec1.model.entity.StudentEnrollment;

import java.util.ArrayList;
import java.util.List;

public class GradeRepository {

    private final List<Grade> grades = new ArrayList<>();

    public void save(Grade grade) {
        grades.add(grade);
    }

    public List<Grade> findAll() {
        return new ArrayList<>(grades);
    }

    public List<Grade> findByStudentEnrollment(StudentEnrollment studentEnrollment) {
        List<Grade> result = new ArrayList<>();
        for (Grade grade : grades) {
            if (grade.getStudentEnrollment() != null
                    && grade.getStudentEnrollment().equals(studentEnrollment)) {
                result.add(grade);
            }
        }
        return result;
    }

    public List<Grade> findByExam(Exam exam) {
        List<Grade> result = new ArrayList<>();
        for (Grade grade : grades) {
            if (grade.getExam() != null && grade.getExam().equals(exam)) {
                result.add(grade);
            }
        }
        return result;
    }

    public boolean existsByStudentEnrollmentAndExam(StudentEnrollment studentEnrollment, Exam exam) {
        for (Grade grade : grades) {
            if (grade.getStudentEnrollment() != null
                    && grade.getStudentEnrollment().equals(studentEnrollment)
                    && grade.getExam() != null
                    && grade.getExam().equals(exam)) {
                return true;
            }
        }
        return false;
    }

    public void update(Grade original, Grade nuevo) {
        int index = grades.indexOf(original);
        if (index != -1) {
            grades.set(index, nuevo);
        }
    }

    public boolean delete(Grade grade) {
        return grades.remove(grade);
    }
}
