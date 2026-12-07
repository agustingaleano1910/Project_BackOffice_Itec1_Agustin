package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.StudentCareer;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.model.enums.CourseStatus;

import java.util.ArrayList;
import java.util.List;

public class StudentEnrollmentRepository {

    private final List<StudentEnrollment> studentEnrollments = new ArrayList<>();

    public StudentEnrollmentRepository(StudentCareerRepository studentCareerRepository,
                                       SubjectSectionRepository subjectSectionRepository) {
        StudentCareer marcos = studentCareerRepository.findByStudentDni("35123456").orElseThrow();
        StudentCareer carlos = studentCareerRepository.findByStudentDni("36123456").orElseThrow();
        StudentCareer sofia = studentCareerRepository.findByStudentDni("37123456").orElseThrow();

        SubjectSection programacion1 = subjectSectionRepository.findBySubjectName("Programación I").orElseThrow();
        SubjectSection baseDeDatos = subjectSectionRepository.findBySubjectName("Base de Datos").orElseThrow();
        SubjectSection programacion2 = subjectSectionRepository.findBySubjectName("Programación II").orElseThrow();

        studentEnrollments.add(new StudentEnrollment(8.5, CourseStatus.APROBADO, marcos, programacion1));
        studentEnrollments.add(new StudentEnrollment(7.0, CourseStatus.REGULAR, carlos, baseDeDatos));
        studentEnrollments.add(new StudentEnrollment(null, CourseStatus.RECURSA, sofia, programacion2));
    }

    public void save(StudentEnrollment studentEnrollment) {
        studentEnrollments.add(studentEnrollment);
    }

    public List<StudentEnrollment> findAll() {
        return new ArrayList<>(studentEnrollments);
    }

    public List<StudentEnrollment> findByStudentCareer(StudentCareer studentCareer) {
        List<StudentEnrollment> result = new ArrayList<>();
        for (StudentEnrollment enrollment : studentEnrollments) {
            if (enrollment.getStudentCareer() != null
                    && enrollment.getStudentCareer().equals(studentCareer)) {
                result.add(enrollment);
            }
        }
        return result;
    }

    public List<StudentEnrollment> findBySubjectSection(SubjectSection subjectSection) {
        List<StudentEnrollment> result = new ArrayList<>();
        for (StudentEnrollment enrollment : studentEnrollments) {
            if (enrollment.getSubjectSection() != null
                    && enrollment.getSubjectSection().equals(subjectSection)) {
                result.add(enrollment);
            }
        }
        return result;
    }

    public boolean existsByStudentCareerAndSubjectSection(StudentCareer studentCareer, SubjectSection subjectSection) {
        for (StudentEnrollment enrollment : studentEnrollments) {
            if (enrollment.getStudentCareer() != null
                    && enrollment.getStudentCareer().equals(studentCareer)
                    && enrollment.getSubjectSection() != null
                    && enrollment.getSubjectSection().equals(subjectSection)) {
                return true;
            }
        }
        return false;
    }

    public boolean delete(StudentEnrollment studentEnrollment) {
        return studentEnrollments.remove(studentEnrollment);
    }
}
