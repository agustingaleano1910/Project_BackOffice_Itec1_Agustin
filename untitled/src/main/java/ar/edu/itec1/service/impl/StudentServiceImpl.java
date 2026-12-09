package ar.edu.itec1.service.impl;

import ar.edu.itec1.model.entity.Career;
import ar.edu.itec1.model.entity.Student;
import ar.edu.itec1.model.entity.StudentCareer;
import ar.edu.itec1.model.entity.StudyPlan;
import ar.edu.itec1.repository.StudentCareerRepository;
import ar.edu.itec1.repository.StudentEnrollmentRepository;
import ar.edu.itec1.repository.StudentRepository;
import ar.edu.itec1.service.StudentService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository students;
    private final StudentCareerRepository studentCareers;
    private final StudentEnrollmentRepository enrollments;

    public StudentServiceImpl(StudentRepository students,
                              StudentCareerRepository studentCareers,
                              StudentEnrollmentRepository enrollments) {
        this.students = students;
        this.studentCareers = studentCareers;
        this.enrollments = enrollments;
    }

    @Override
    public Student create(Student student, Career career, StudyPlan studyPlan) {
        if (students.findByDni(student.getDni()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un alumno con el DNI " + student.getDni());
        }
        if (career == null) {
            throw new IllegalArgumentException("La carrera es obligatoria");
        }
        if (studyPlan != null && studyPlan.getCareer() != null && !studyPlan.getCareer().equals(career)) {
            throw new IllegalArgumentException("El plan de estudio no pertenece a la carrera");
        }

        students.save(student);

        StudentCareer link = new StudentCareer(LocalDate.now().getYear(), student, career);
        link.setStudyPlan(studyPlan);
        studentCareers.save(link);
        return student;
    }

    @Override
    public Student update(String dni, Student student) {
        Student existing = findByDni(dni)
                .orElseThrow(() -> new IllegalArgumentException("No existe un alumno con DNI " + dni));

        if (!existing.getDni().equalsIgnoreCase(student.getDni())
                && students.findByDni(student.getDni()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un alumno con el DNI " + student.getDni());
        }

        existing.setFirstName(student.getFirstName());
        existing.setLastName(student.getLastName());
        existing.setDni(student.getDni());
        existing.setEmail(student.getEmail());
        existing.setPhoneNumber(student.getPhoneNumber());
        students.update(existing);
        return existing;
    }

    @Override
    public List<Student> findAll() {
        return students.findAll();
    }

    @Override
    public Optional<Student> findByDni(String dni) {
        return students.findByDni(dni);
    }

    @Override
    public void deleteByDni(String dni) {
        Student student = findByDni(dni)
                .orElseThrow(() -> new IllegalArgumentException("No existe un alumno con DNI " + dni));

        List<StudentCareer> links = studentCareers.findByStudent(student);
        for (StudentCareer link : links) {
            if (!enrollments.findByStudentCareer(link).isEmpty()) {
                throw new IllegalArgumentException("No se puede eliminar el alumno: tiene inscripciones");
            }
        }
        for (StudentCareer link : links) {
            studentCareers.delete(link);
        }
        students.delete(dni);
    }
}
