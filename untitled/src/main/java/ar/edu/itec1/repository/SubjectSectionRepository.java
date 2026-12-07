package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.Professor;
import ar.edu.itec1.model.entity.Quadrimester;
import ar.edu.itec1.model.entity.Subject;
import ar.edu.itec1.model.entity.SubjectSection;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SubjectSectionRepository {

    private final List<SubjectSection> subjectSections = new ArrayList<>();

    public SubjectSectionRepository(SubjectRepository subjectRepository,
                                    ProfessorRepository professorRepository,
                                    QuadrimesterRepository quadrimesterRepository) {
        Subject programacion1 = subjectRepository.findByName("Programación I").orElseThrow();
        Subject programacion2 = subjectRepository.findByName("Programación II").orElseThrow();
        Subject baseDeDatos = subjectRepository.findByName("Base de Datos").orElseThrow();

        Professor ana = professorRepository.findByName("Ana", "Gomez").orElseThrow();
        Professor carlos = professorRepository.findByName("Carlos", "Perez").orElseThrow();
        Professor maria = professorRepository.findByName("Maria", "Diaz").orElseThrow();

        Quadrimester primero2026 = quadrimesterRepository.findByYearAndNumber(2026, 1).orElseThrow();
        Quadrimester segundo2026 = quadrimesterRepository.findByYearAndNumber(2026, 2).orElseThrow();
        Quadrimester segundo2025 = quadrimesterRepository.findByYearAndNumber(2025, 2).orElseThrow();

        subjectSections.add(new SubjectSection(programacion1, ana, primero2026));
        subjectSections.add(new SubjectSection(baseDeDatos, carlos, segundo2026));
        subjectSections.add(new SubjectSection(programacion2, maria, segundo2025));
    }

    public void save(SubjectSection subjectSection) {
        subjectSections.add(subjectSection);
    }

    public List<SubjectSection> findAll() {
        return new ArrayList<>(subjectSections);
    }

    public List<SubjectSection> findBySubject(Subject subject) {
        List<SubjectSection> result = new ArrayList<>();
        for (SubjectSection section : subjectSections) {
            if (section.getSubject() != null && section.getSubject().equals(subject)) {
                result.add(section);
            }
        }
        return result;
    }

    public List<SubjectSection> findByProfessor(Professor professor) {
        List<SubjectSection> result = new ArrayList<>();
        for (SubjectSection section : subjectSections) {
            if (section.getProfessor() != null && section.getProfessor().equals(professor)) {
                result.add(section);
            }
        }
        return result;
    }

    public Optional<SubjectSection> findBySubjectName(String subjectName) {
        for (SubjectSection section : subjectSections) {
            if (section.getSubject() != null
                    && section.getSubject().getName() != null
                    && section.getSubject().getName().equalsIgnoreCase(subjectName)) {
                return Optional.of(section);
            }
        }
        return Optional.empty();
    }
}
