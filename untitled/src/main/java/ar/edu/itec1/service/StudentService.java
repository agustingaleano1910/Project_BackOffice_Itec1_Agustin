package ar.edu.itec1.service;

import ar.edu.itec1.model.entity.Career;
import ar.edu.itec1.model.entity.Student;
import ar.edu.itec1.model.entity.StudyPlan;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    Student create(Student student, Career career, StudyPlan studyPlan);

    Student update(String dni, Student student);

    List<Student> findAll();

    Optional<Student> findByDni(String dni);

    void deleteByDni(String dni);
}
