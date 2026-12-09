package ar.edu.itec1.controller;

import ar.edu.itec1.model.entity.StudentCareer;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.repository.StudentCareerRepository;
import ar.edu.itec1.repository.SubjectSectionRepository;
import ar.edu.itec1.service.StudentEnrollmentService;

import java.util.List;

public class StudentEnrollmentController {

    private final StudentEnrollmentService enrollmentService;
    private final StudentCareerRepository studentCareerRepository;
    private final SubjectSectionRepository subjectSectionRepository;

    public StudentEnrollmentController(StudentEnrollmentService enrollmentService,
                                       StudentCareerRepository studentCareerRepository,
                                       SubjectSectionRepository subjectSectionRepository) {
        this.enrollmentService = enrollmentService;
        this.studentCareerRepository = studentCareerRepository;
        this.subjectSectionRepository = subjectSectionRepository;
    }

    /** Pide al service que inscriba y devuelve la inscripción creada. */
    public StudentEnrollment enroll(StudentCareer studentCareer, SubjectSection subjectSection) {
        return enrollmentService.enroll(studentCareer, subjectSection);
    }

    /** Devuelve todas las inscripciones para listarlas en pantalla. */
    public List<StudentEnrollment> listAll() {
        return enrollmentService.findAll();
    }

    /** Elimina una inscripción (el service valida asistencias y notas). */
    public void unenroll(StudentEnrollment enrollment) {
        enrollmentService.unenroll(enrollment);
    }

    /** Catálogo para elegir a qué vínculo alumno-carrera inscribir. */
    public List<StudentCareer> listStudentCareers() {
        return studentCareerRepository.findAll();
    }

    /** Catálogo de comisiones disponibles para elegir. */
    public List<SubjectSection> listSections() {
        return subjectSectionRepository.findAll();
    }
}
