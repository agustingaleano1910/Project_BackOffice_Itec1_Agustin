package ar.edu.itec1.service;

import ar.edu.itec1.model.entity.Attendance;
import ar.edu.itec1.model.entity.ClassSchedule;
import ar.edu.itec1.model.entity.StudentEnrollment;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceService {

    Attendance register(StudentEnrollment enrollment, ClassSchedule classSchedule, LocalDate date, boolean present);

    List<Attendance> findAll();

    List<Attendance> findByEnrollment(StudentEnrollment enrollment);

    long countTotal(StudentEnrollment enrollment);

    long countPresent(StudentEnrollment enrollment);

    double attendancePercentage(StudentEnrollment enrollment);

    boolean meetsRegularity(StudentEnrollment enrollment);

    void delete(Attendance attendance);
}
