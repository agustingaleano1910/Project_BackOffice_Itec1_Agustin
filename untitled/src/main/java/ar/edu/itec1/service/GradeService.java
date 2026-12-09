package ar.edu.itec1.service;

import ar.edu.itec1.model.entity.Exam;
import ar.edu.itec1.model.entity.Grade;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.model.enums.CourseStatus;

import java.util.List;

public interface GradeService {

    Grade register(StudentEnrollment enrollment, Exam exam, Double value);

    Grade update(Grade grade, Double value);

    List<Grade> findAll();

    List<Grade> findByEnrollment(StudentEnrollment enrollment);

    CourseStatus resolveFinalStatus(StudentEnrollment enrollment);

    void delete(Grade grade);
}
