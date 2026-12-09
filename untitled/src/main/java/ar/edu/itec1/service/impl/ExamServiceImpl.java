package ar.edu.itec1.service.impl;

import ar.edu.itec1.model.entity.Exam;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.model.enums.EvaluationType;
import ar.edu.itec1.repository.ExamRepository;
import ar.edu.itec1.repository.GradeRepository;
import ar.edu.itec1.service.ExamService;

import java.time.LocalDate;
import java.util.List;

public class ExamServiceImpl implements ExamService {

    private final ExamRepository exams;
    private final GradeRepository grades;

    public ExamServiceImpl(ExamRepository exams, GradeRepository grades) {
        this.exams = exams;
        this.grades = grades;
    }

    @Override
    public Exam create(SubjectSection subjectSection, EvaluationType type, LocalDate date) {
        Exam exam = new Exam(date, type, subjectSection);
        exams.save(exam);
        return exam;
    }

    @Override
    public List<Exam> findAll() {
        return exams.findAll();
    }

    @Override
    public List<Exam> findBySubjectSection(SubjectSection subjectSection) {
        return exams.findBySubjectSection(subjectSection);
    }

    @Override
    public void delete(Exam exam) {
        if (!grades.findByExam(exam).isEmpty()) {
            throw new IllegalArgumentException("No se puede eliminar el examen: tiene notas registradas");
        }
        exams.delete(exam);
    }
}
