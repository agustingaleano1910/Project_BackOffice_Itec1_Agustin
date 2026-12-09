package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.Career;
import ar.edu.itec1.model.entity.Student;
import ar.edu.itec1.model.entity.StudentCareer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentCareerRepository {

    private final List<StudentCareer> studentCareers = new ArrayList<>();

    public StudentCareerRepository(StudentRepository studentRepository, CareerRepository careerRepository) {
        Student marcos = studentRepository.findByDni("35123456").orElseThrow();
        Student carlos = studentRepository.findByDni("36123456").orElseThrow();
        Student sofia = studentRepository.findByDni("37123456").orElseThrow();

        Career programacion = careerRepository.findByName("Tecnicatura Superior en Programación").orElseThrow();
        Career analisis = careerRepository.findByName("Tecnicatura en Análisis de Sistemas").orElseThrow();
        Career desarrollo = careerRepository.findByName("Licenciatura en Desarrollo de Software").orElseThrow();

        studentCareers.add(new StudentCareer(2024, marcos, programacion));
        studentCareers.add(new StudentCareer(2024, carlos, analisis));
        studentCareers.add(new StudentCareer(2025, sofia, desarrollo));
    }

    public void save(StudentCareer studentCareer) {
        studentCareers.add(studentCareer);
    }

    public boolean delete(StudentCareer studentCareer) {
        return studentCareers.remove(studentCareer);
    }

    public List<StudentCareer> findAll() {
        return new ArrayList<>(studentCareers);
    }

    public List<StudentCareer> findByStudent(Student student) {
        List<StudentCareer> result = new ArrayList<>();
        for (StudentCareer studentCareer : studentCareers) {
            if (studentCareer.getStudent() != null && studentCareer.getStudent().equals(student)) {
                result.add(studentCareer);
            }
        }
        return result;
    }

    public Optional<StudentCareer> findByStudentDni(String dni) {
        for (StudentCareer studentCareer : studentCareers) {
            if (studentCareer.getStudent() != null
                    && studentCareer.getStudent().getDni() != null
                    && studentCareer.getStudent().getDni().equalsIgnoreCase(dni)) {
                return Optional.of(studentCareer);
            }
        }
        return Optional.empty();
    }
}
