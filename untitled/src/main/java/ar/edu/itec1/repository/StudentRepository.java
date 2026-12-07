package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public StudentRepository() {
        students.add(new Student("Marcos", "Franco", "35123456", "marcos12@ejemplo.com", "3764123456"));
        students.add(new Student("Carlos", "Gutierrez", "36123456", "aaaa12@ejemplo.com", "3764987456"));
        students.add(new Student("Sofia", "Lopez", "37123456", "taaa12@ejemplo.com", "3764745698"));
    }

    public void save(Student student) {
        students.add(student);
    }

    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    public Optional<Student> findByDni(String dni) {
        for (Student student : students) {
            if (student.getDni() != null && student.getDni().equalsIgnoreCase(dni)) {
                return Optional.of(student);
            }
        }
        return Optional.empty();
    }

    public List<Student> findByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getFirstName().toLowerCase().contains(name.toLowerCase())
                    || student.getLastName().toLowerCase().contains(name.toLowerCase())) {
                result.add(student);
            }
        }
        return result;
    }

    public void update(Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getDni().equalsIgnoreCase(student.getDni())) {
                students.set(i, student);
                return;
            }
        }
    }

    public boolean delete(String dni) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getDni() != null && students.get(i).getDni().equalsIgnoreCase(dni)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }
}
