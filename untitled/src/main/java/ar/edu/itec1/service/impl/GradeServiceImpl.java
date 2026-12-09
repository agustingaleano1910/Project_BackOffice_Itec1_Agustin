package ar.edu.itec1.service.impl;

import ar.edu.itec1.model.entity.Exam;
import ar.edu.itec1.model.entity.Grade;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.model.enums.CourseStatus;
import ar.edu.itec1.model.enums.EvaluationType;
import ar.edu.itec1.repository.GradeRepository;
import ar.edu.itec1.service.AttendanceService;
import ar.edu.itec1.service.GradeService;

import java.util.List;

public class GradeServiceImpl implements GradeService {

    private static final double MINIMUM_GRADE = 1.0;
    private static final double MAXIMUM_GRADE = 10.0;
    private static final double APPROVED_GRADE = 6.0;
    private static final double MINIMUM_ATTENDANCE = 70.0;

    private final GradeRepository grades;
    private final AttendanceService attendanceService;

    public GradeServiceImpl(GradeRepository grades, AttendanceService attendanceService) {
        this.grades = grades;
        this.attendanceService = attendanceService;
    }

    @Override
    public Grade register(StudentEnrollment enrollment, Exam exam, Double value) {
        if (grades.existsByStudentEnrollmentAndExam(enrollment, exam)) {
            throw new IllegalArgumentException("Ya existe una nota para esa inscripción en ese examen");
        }
        validateValue(value);
        Grade grade = new Grade(value, enrollment, exam);
        grades.save(grade);
        resolveFinalStatus(enrollment);
        return grade;
    }

    @Override
    public Grade update(Grade grade, Double value) {
        validateValue(value);
        grade.setValue(value);
        grades.update(grade, grade);
        resolveFinalStatus(grade.getStudentEnrollment());
        return grade;
    }

    @Override
    public List<Grade> findAll() {
        return grades.findAll();
    }

    @Override
    public List<Grade> findByEnrollment(StudentEnrollment enrollment) {
        return grades.findByStudentEnrollment(enrollment);
    }

    @Override
    public CourseStatus resolveFinalStatus(StudentEnrollment enrollment) {
        long total = attendanceService.countTotal(enrollment);
        double percentage = attendanceService.attendancePercentage(enrollment);
        Double finalGrade = findApprovedFinalGrade(enrollment);

        CourseStatus status;
        if (total > 0 && percentage < MINIMUM_ATTENDANCE) {
            status = CourseStatus.RECURSA;
        } else if (finalGrade != null) {
            status = CourseStatus.APROBADO;
        } else if (total > 0) {
            status = CourseStatus.REGULAR;
        } else {
            status = null;
        }

        enrollment.setFinalState(status);
        enrollment.setFinalGrade(status == CourseStatus.APROBADO ? finalGrade : null);
        return status;
    }

    @Override
    public void delete(Grade grade) {
        StudentEnrollment enrollment = grade.getStudentEnrollment();
        grades.delete(grade);
        if (enrollment != null) {
            resolveFinalStatus(enrollment);
        }
    }

    private void validateValue(Double value) {
        if (value == null || value < MINIMUM_GRADE || value > MAXIMUM_GRADE) {
            throw new IllegalArgumentException("La nota debe estar entre 1 y 10");
        }
    }

    private Double findApprovedFinalGrade(StudentEnrollment enrollment) {
        for (Grade grade : grades.findByStudentEnrollment(enrollment)) {
            if (grade.getExam() != null
                    && grade.getExam().getType() == EvaluationType.FINAL
                    && grade.getValue() != null
                    && grade.getValue() >= APPROVED_GRADE) {
                return grade.getValue();
            }
        }
        return null;
    }
}
