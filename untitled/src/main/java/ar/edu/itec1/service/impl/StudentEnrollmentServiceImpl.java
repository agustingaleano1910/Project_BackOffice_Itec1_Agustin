package ar.edu.itec1.service.impl;

import ar.edu.itec1.model.entity.ClassSchedule;
import ar.edu.itec1.model.entity.StudentCareer;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.model.entity.Subject;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.repository.AttendanceRepository;
import ar.edu.itec1.repository.ClassScheduleRepository;
import ar.edu.itec1.repository.GradeRepository;
import ar.edu.itec1.repository.StudentEnrollmentRepository;
import ar.edu.itec1.service.StudentEnrollmentService;

import java.util.List;
import java.util.Optional;

public class StudentEnrollmentServiceImpl implements StudentEnrollmentService {

    private final StudentEnrollmentRepository enrollments;
    private final ClassScheduleRepository schedules;
    private final AttendanceRepository attendances;
    private final GradeRepository grades;

    public StudentEnrollmentServiceImpl(StudentEnrollmentRepository enrollments,
                                        ClassScheduleRepository schedules,
                                        AttendanceRepository attendances,
                                        GradeRepository grades) {
        this.enrollments = enrollments;
        this.schedules = schedules;
        this.attendances = attendances;
        this.grades = grades;
    }

    @Override
    public StudentEnrollment enroll(StudentCareer studentCareer, SubjectSection subjectSection) {
        if (enrollments.existsByStudentCareerAndSubjectSection(studentCareer, subjectSection)) {
            throw new IllegalArgumentException("El alumno ya está inscripto en esa comisión");
        }
        validateStudyPlan(studentCareer, subjectSection);
        validateScheduleOverlap(studentCareer, subjectSection);

        StudentEnrollment enrollment = new StudentEnrollment(null, null, studentCareer, subjectSection);
        enrollments.save(enrollment);
        return enrollment;
    }

    @Override
    public List<StudentEnrollment> findAll() {
        return enrollments.findAll();
    }

    @Override
    public Optional<StudentEnrollment> findByStudentCareerAndSubjectSection(StudentCareer studentCareer,
                                                                             SubjectSection subjectSection) {
        for (StudentEnrollment enrollment : enrollments.findByStudentCareer(studentCareer)) {
            if (enrollment.getSubjectSection().equals(subjectSection)) {
                return Optional.of(enrollment);
            }
        }
        return Optional.empty();
    }

    @Override
    public void unenroll(StudentEnrollment enrollment) {
        if (!attendances.findByStudentEnrollment(enrollment).isEmpty()) {
            throw new IllegalArgumentException("No se puede desinscribir: tiene asistencias registradas");
        }
        if (!grades.findByStudentEnrollment(enrollment).isEmpty()) {
            throw new IllegalArgumentException("No se puede desinscribir: tiene notas registradas");
        }
        enrollments.delete(enrollment);
    }

    private void validateStudyPlan(StudentCareer studentCareer, SubjectSection subjectSection) {
        Subject subject = subjectSection.getSubject();
        if (subject == null || subject.getStudyPlan() == null || studentCareer.getStudyPlan() == null) {
            return;
        }
        if (!subject.getStudyPlan().equals(studentCareer.getStudyPlan())) {
            throw new IllegalArgumentException("La materia no pertenece al plan de estudio del alumno");
        }
    }

    private void validateScheduleOverlap(StudentCareer studentCareer, SubjectSection subjectSection) {
        if (subjectSection.getQuadrimester() == null) {
            return;
        }
        for (StudentEnrollment current : enrollments.findByStudentCareer(studentCareer)) {
            SubjectSection currentSection = current.getSubjectSection();
            if (currentSection.getQuadrimester() == null
                    || !currentSection.getQuadrimester().equals(subjectSection.getQuadrimester())) {
                continue;
            }
            for (ClassSchedule currentSchedule : schedules.findBySubjectSection(currentSection)) {
                for (ClassSchedule newSchedule : schedules.findBySubjectSection(subjectSection)) {
                    if (currentSchedule.overlaps(newSchedule)) {
                        throw new IllegalArgumentException(
                                "El alumno ya tiene una comisión con horario superpuesto en ese cuatrimestre");
                    }
                }
            }
        }
    }
}
