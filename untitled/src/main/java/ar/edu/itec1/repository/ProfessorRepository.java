package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.Professor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProfessorRepository {

    private final List<Professor> professors = new ArrayList<>();

    public ProfessorRepository() {
        professors.add(new Professor("Ana", "Gomez", "30111222", "ana@ejemplo.com", "3764000001"));
        professors.add(new Professor("Carlos", "Perez", "30222333", "carlos@ejemplo.com", "3764000002"));
        professors.add(new Professor("Maria", "Diaz", "30333444", "maria@ejemplo.com", "3764000003"));
    }

    public void save(Professor professor) {
        professors.add(professor);
    }

    public List<Professor> findAll() {
        return new ArrayList<>(professors);
    }

    public Optional<Professor> findByName(String firstName, String lastName) {
        for (Professor professor : professors) {
            if (professor.getFirstName().equalsIgnoreCase(firstName)
                    && professor.getLastName().equalsIgnoreCase(lastName)) {
                return Optional.of(professor);
            }
        }
        return Optional.empty();
    }
}
