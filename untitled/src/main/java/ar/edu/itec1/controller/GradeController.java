package ar.edu.itec1.controller;

import ar.edu.itec1.model.entity.Exam;
import ar.edu.itec1.model.entity.Grade;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.service.ExamService;
import ar.edu.itec1.service.GradeService;
import ar.edu.itec1.service.StudentEnrollmentService;

import java.util.List;

public class GradeController {

    private final GradeService gradeService;
    private final StudentEnrollmentService enrollmentService;
    private final ExamService examService;

    public GradeController(GradeService gradeService,
                           StudentEnrollmentService enrollmentService,
                           ExamService examService) {
        this.gradeService = gradeService;
        this.enrollmentService = enrollmentService;
        this.examService = examService;
    }

    /** Carga la nota. */
    public Grade register(StudentEnrollment enrollment, Exam exam, Double value) {
        return gradeService.register(enrollment, exam, value);
    }

    /** Edita el valor de la nota. */
    public Grade update(Grade grade, Double value) {
        return gradeService.update(grade, value);
    }

    /** Listado completo. */
    public List<Grade> listAll() {
        return gradeService.findAll();
    }

    /** Notas de una inscripción. */
    public List<Grade> listByEnrollment(StudentEnrollment enrollment) {
        return gradeService.findByEnrollment(enrollment);
    }

    /** Baja de la nota. */
    public void delete(Grade grade) {
        gradeService.delete(grade);
    }

    /** Catálogo de inscripciones para elegir. */
    public List<StudentEnrollment> listEnrollments() {
        return enrollmentService.findAll();
    }

    /** Exámenes de la comisión, para elegir a qué evaluación corresponde la nota. */
    public List<Exam> listExams(SubjectSection subjectSection) {
        return examService.findBySubjectSection(subjectSection);
    }
}
