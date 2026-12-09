package ar.edu.itec1.service;

import ar.edu.itec1.model.entity.StudentCareer;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.model.entity.SubjectSection;

import java.util.List;
import java.util.Optional;

public interface StudentEnrollmentService {

    StudentEnrollment enroll(StudentCareer studentCareer, SubjectSection subjectSection);

    List<StudentEnrollment> findAll();

    Optional<StudentEnrollment> findByStudentCareerAndSubjectSection(StudentCareer studentCareer,
                                                                     SubjectSection subjectSection);

    void unenroll(StudentEnrollment enrollment);
}
