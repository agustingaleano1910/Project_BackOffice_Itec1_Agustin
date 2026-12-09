package ar.edu.itec1.service.impl;

import ar.edu.itec1.model.entity.Attendance;
import ar.edu.itec1.model.entity.ClassSchedule;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.repository.AttendanceRepository;
import ar.edu.itec1.service.AttendanceService;

import java.time.LocalDate;
import java.util.List;

public class AttendanceServiceImpl implements AttendanceService {

    private static final double MINIMUM_ATTENDANCE = 70.0;

    private final AttendanceRepository attendances;

    public AttendanceServiceImpl(AttendanceRepository attendances) {
        this.attendances = attendances;
    }

    @Override
    public Attendance register(StudentEnrollment enrollment, ClassSchedule classSchedule,
                               LocalDate date, boolean present) {
        if (attendances.existsByStudentEnrollmentAndDate(enrollment, date)) {
            throw new IllegalArgumentException(
                    "Ya hay una asistencia registrada para esa inscripción en la fecha " + date);
        }
        Attendance attendance = new Attendance(date, present, enrollment, classSchedule);
        attendances.save(attendance);
        return attendance;
    }

    @Override
    public List<Attendance> findAll() {
        return attendances.findAll();
    }

    @Override
    public List<Attendance> findByEnrollment(StudentEnrollment enrollment) {
        return attendances.findByStudentEnrollment(enrollment);
    }

    @Override
    public long countTotal(StudentEnrollment enrollment) {
        return attendances.findByStudentEnrollment(enrollment).size();
    }

    @Override
    public long countPresent(StudentEnrollment enrollment) {
        long count = 0;
        for (Attendance attendance : attendances.findByStudentEnrollment(enrollment)) {
            if (Boolean.TRUE.equals(attendance.getPresent())) {
                count++;
            }
        }
        return count;
    }

    @Override
    public double attendancePercentage(StudentEnrollment enrollment) {
        long total = countTotal(enrollment);
        if (total == 0) {
            return 0.0;
        }
        return countPresent(enrollment) * 100.0 / total;
    }

    @Override
    public boolean meetsRegularity(StudentEnrollment enrollment) {
        return attendancePercentage(enrollment) >= MINIMUM_ATTENDANCE;
    }

    @Override
    public void delete(Attendance attendance) {
        attendances.delete(attendance);
    }
}
