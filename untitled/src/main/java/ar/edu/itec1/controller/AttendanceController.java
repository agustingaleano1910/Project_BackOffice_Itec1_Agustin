package ar.edu.itec1.controller;

import ar.edu.itec1.model.entity.Attendance;
import ar.edu.itec1.model.entity.ClassSchedule;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.repository.ClassScheduleRepository;
import ar.edu.itec1.service.AttendanceService;
import ar.edu.itec1.service.StudentEnrollmentService;

import java.time.LocalDate;
import java.util.List;

public class AttendanceController {

    private final AttendanceService attendanceService;
    private final StudentEnrollmentService enrollmentService;
    private final ClassScheduleRepository classScheduleRepository;

    public AttendanceController(AttendanceService attendanceService,
                                StudentEnrollmentService enrollmentService,
                                ClassScheduleRepository classScheduleRepository) {
        this.attendanceService = attendanceService;
        this.enrollmentService = enrollmentService;
        this.classScheduleRepository = classScheduleRepository;
    }

    /** Registra la asistencia. */
    public Attendance register(StudentEnrollment enrollment, ClassSchedule classSchedule,
                               LocalDate date, boolean present) {
        return attendanceService.register(enrollment, classSchedule, date, present);
    }

    /** Listado completo. */
    public List<Attendance> listAll() {
        return attendanceService.findAll();
    }

    /** Asistencias de una inscripción. */
    public List<Attendance> listByEnrollment(StudentEnrollment enrollment) {
        return attendanceService.findByEnrollment(enrollment);
    }

    /** Catálogo de inscripciones para elegir. */
    public List<StudentEnrollment> listEnrollments() {
        return enrollmentService.findAll();
    }

    /** Horarios de la comisión, para asociar la asistencia a una clase. */
    public List<ClassSchedule> listSchedules(SubjectSection subjectSection) {
        return classScheduleRepository.findBySubjectSection(subjectSection);
    }

    /** Total de clases registradas. */
    public long countTotal(StudentEnrollment enrollment) {
        return attendanceService.countTotal(enrollment);
    }

    /** Total de presentes. */
    public long countPresent(StudentEnrollment enrollment) {
        return attendanceService.countPresent(enrollment);
    }

    /** Porcentaje de asistencia. */
    public double percentage(StudentEnrollment enrollment) {
        return attendanceService.attendancePercentage(enrollment);
    }

    /** Regla del 70%. */
    public boolean isRegular(StudentEnrollment enrollment) {
        return attendanceService.meetsRegularity(enrollment);
    }

    /** Baja de la asistencia. */
    public void delete(Attendance attendance) {
        attendanceService.delete(attendance);
    }
}
