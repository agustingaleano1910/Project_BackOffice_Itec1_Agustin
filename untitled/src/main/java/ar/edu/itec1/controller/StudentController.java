package ar.edu.itec1.controller;

import ar.edu.itec1.model.entity.Career;
import ar.edu.itec1.model.entity.Student;
import ar.edu.itec1.model.entity.StudyPlan;
import ar.edu.itec1.repository.CareerRepository;
import ar.edu.itec1.repository.StudyPlanRepository;
import ar.edu.itec1.service.StudentService;

import java.util.ArrayList;
import java.util.List;

public class StudentController {

    private final StudentService studentService;
    private final CareerRepository careerRepository;
    private final StudyPlanRepository studyPlanRepository;

    public StudentController(StudentService studentService,
                             CareerRepository careerRepository,
                             StudyPlanRepository studyPlanRepository) {
        this.studentService = studentService;
        this.careerRepository = careerRepository;
        this.studyPlanRepository = studyPlanRepository;
    }

    /** Alta con carrera y plan. */
    public Student create(Student student, Career career, StudyPlan studyPlan) {
        return studentService.create(student, career, studyPlan);
    }

    /** Edición de datos personales. */
    public Student update(String dni, Student student) {
        return studentService.update(dni, student);
    }

    /** Listado completo. */
    public List<Student> listAll() {
        return studentService.findAll();
    }

    /** Busca por DNI o lanza el error de "no encontrado". */
    public Student findByDni(String dni) {
        return studentService.findByDni(dni)
                .orElseThrow(() -> new IllegalArgumentException("No existe el alumno con DNI " + dni));
    }

    /** Baja del alumno. */
    public void delete(String dni) {
        studentService.deleteByDni(dni);
    }

    /** Catálogo de carreras para el alta. */
    public List<Career> listCareers() {
        return careerRepository.findAll();
    }

    /** Catálogo de planes de estudio de una carrera. */
    public List<StudyPlan> listStudyPlans(Career career) {
        List<StudyPlan> result = new ArrayList<>();
        for (StudyPlan studyPlan : studyPlanRepository.findAll()) {
            if (studyPlan.getCareer() != null && studyPlan.getCareer().equals(career)) {
                result.add(studyPlan);
            }
        }
        return result;
    }
}
