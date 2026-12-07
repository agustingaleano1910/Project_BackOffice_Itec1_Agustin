package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.Career;
import ar.edu.itec1.model.entity.StudyPlan;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudyPlanRepository {

    private final List<StudyPlan> studyPlans = new ArrayList<>();

    public StudyPlanRepository(CareerRepository careerRepository) {
        Career programacion = careerRepository.findByName("Tecnicatura Superior en Programación").orElseThrow();
        Career analisis = careerRepository.findByName("Tecnicatura en Análisis de Sistemas").orElseThrow();
        Career desarrollo = careerRepository.findByName("Licenciatura en Desarrollo de Software").orElseThrow();

        studyPlans.add(new StudyPlan("Plan 2024 - Programación",
                LocalDate.of(2024, 1, 1), LocalDate.of(2028, 12, 31), programacion));
        studyPlans.add(new StudyPlan("Plan 2023 - Análisis",
                LocalDate.of(2023, 1, 1), LocalDate.of(2027, 12, 31), analisis));
        studyPlans.add(new StudyPlan("Plan 2025 - Desarrollo",
                LocalDate.of(2025, 1, 1), LocalDate.of(2029, 12, 31), desarrollo));
    }

    public void save(StudyPlan studyPlan) {
        studyPlans.add(studyPlan);
    }

    public List<StudyPlan> findAll() {
        return new ArrayList<>(studyPlans);
    }

    public Optional<StudyPlan> findByName(String name) {
        for (StudyPlan studyPlan : studyPlans) {
            if (studyPlan.getName() != null && studyPlan.getName().equalsIgnoreCase(name)) {
                return Optional.of(studyPlan);
            }
        }
        return Optional.empty();
    }
}
