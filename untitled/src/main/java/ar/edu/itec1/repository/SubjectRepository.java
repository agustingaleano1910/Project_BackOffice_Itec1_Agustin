package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.StudyPlan;
import ar.edu.itec1.model.entity.Subject;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SubjectRepository {

    private final List<Subject> subjects = new ArrayList<>();

    public SubjectRepository(StudyPlanRepository studyPlanRepository) {
        StudyPlan programacion = studyPlanRepository.findByName("Plan 2024 - Programación").orElseThrow();
        StudyPlan analisis = studyPlanRepository.findByName("Plan 2023 - Análisis").orElseThrow();

        subjects.add(new Subject("Programación I", 1, 1, programacion));
        subjects.add(new Subject("Programación II", 2, 1, programacion));
        subjects.add(new Subject("Base de Datos", 2, 2, analisis));
    }

    public void save(Subject subject) {
        subjects.add(subject);
    }

    public List<Subject> findAll() {
        return new ArrayList<>(subjects);
    }

    public Optional<Subject> findByName(String name) {
        for (Subject subject : subjects) {
            if (subject.getName() != null && subject.getName().equalsIgnoreCase(name)) {
                return Optional.of(subject);
            }
        }
        return Optional.empty();
    }
}
