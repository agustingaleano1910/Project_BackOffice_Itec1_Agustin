package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.Quadrimester;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class QuadrimesterRepository {

    private final List<Quadrimester> quadrimesters = new ArrayList<>();

    public QuadrimesterRepository() {
        quadrimesters.add(new Quadrimester(2026, 1, LocalDate.of(2026, 3, 1), LocalDate.of(2026, 6, 30)));
        quadrimesters.add(new Quadrimester(2026, 2, LocalDate.of(2026, 8, 1), LocalDate.of(2026, 11, 30)));
        quadrimesters.add(new Quadrimester(2025, 2, LocalDate.of(2025, 8, 1), LocalDate.of(2025, 11, 30)));
    }

    public void save(Quadrimester quadrimester) {
        quadrimesters.add(quadrimester);
    }

    public List<Quadrimester> findAll() {
        return new ArrayList<>(quadrimesters);
    }

    public Optional<Quadrimester> findByYearAndNumber(Integer year, Integer number) {
        for (Quadrimester quadrimester : quadrimesters) {
            if (quadrimester.getYear() != null && quadrimester.getYear().equals(year)
                    && quadrimester.getNumber() != null && quadrimester.getNumber().equals(number)) {
                return Optional.of(quadrimester);
            }
        }
        return Optional.empty();
    }
}
