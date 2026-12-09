package ar.edu.itec1.controller;

import ar.edu.itec1.model.entity.Exam;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.model.enums.EvaluationType;
import ar.edu.itec1.repository.SubjectSectionRepository;
import ar.edu.itec1.service.ExamService;

import java.time.LocalDate;
import java.util.List;

public class ExamController {

    private final ExamService examService;
    private final SubjectSectionRepository subjectSectionRepository;

    public ExamController(ExamService examService,
                          SubjectSectionRepository subjectSectionRepository) {
        this.examService = examService;
        this.subjectSectionRepository = subjectSectionRepository;
    }

    /** Crea el examen. */
    public Exam create(SubjectSection subjectSection, EvaluationType type, LocalDate date) {
        return examService.create(subjectSection, type, date);
    }

    /** Listado agrupable por cuatrimestre. */
    public List<Exam> listAll() {
        return examService.findAll();
    }

    /** Baja del examen. */
    public void delete(Exam exam) {
        examService.delete(exam);
    }

    /** Catálogo de comisiones para elegir. */
    public List<SubjectSection> listSections() {
        return subjectSectionRepository.findAll();
    }
}
