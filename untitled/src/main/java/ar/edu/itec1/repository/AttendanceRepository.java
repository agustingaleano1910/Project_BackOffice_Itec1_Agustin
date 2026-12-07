package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.Attendance;
import ar.edu.itec1.model.entity.StudentEnrollment;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AttendanceRepository {

    private final List<Attendance> attendances = new ArrayList<>();

    public void save(Attendance attendance) {
        attendances.add(attendance);
    }

    public List<Attendance> findAll() {
        return new ArrayList<>(attendances);
    }

    public List<Attendance> findByStudentEnrollment(StudentEnrollment studentEnrollment) {
        List<Attendance> result = new ArrayList<>();
        for (Attendance attendance : attendances) {
            if (attendance.getStudentEnrollment() != null
                    && attendance.getStudentEnrollment().equals(studentEnrollment)) {
                result.add(attendance);
            }
        }
        return result;
    }

    public boolean existsByStudentEnrollmentAndDate(StudentEnrollment studentEnrollment, LocalDate date) {
        for (Attendance attendance : attendances) {
            if (attendance.getStudentEnrollment() != null
                    && attendance.getStudentEnrollment().equals(studentEnrollment)
                    && attendance.getDate() != null
                    && attendance.getDate().equals(date)) {
                return true;
            }
        }
        return false;
    }

    public void update(Attendance original, Attendance nuevo) {
        int index = attendances.indexOf(original);
        if (index != -1) {
            attendances.set(index, nuevo);
        }
    }

    public boolean delete(Attendance attendance) {
        return attendances.remove(attendance);
    }
}
