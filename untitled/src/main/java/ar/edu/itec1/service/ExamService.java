package ar.edu.itec1.service;

import ar.edu.itec1.model.entity.Exam;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.model.enums.EvaluationType;

import java.time.LocalDate;
import java.util.List;

public interface ExamService {

    Exam create(SubjectSection subjectSection, EvaluationType type, LocalDate date);

    List<Exam> findAll();

    List<Exam> findBySubjectSection(SubjectSection subjectSection);

    void delete(Exam exam);
}
