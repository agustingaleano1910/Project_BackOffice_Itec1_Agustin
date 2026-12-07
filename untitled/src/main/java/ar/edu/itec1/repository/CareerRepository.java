package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.Career;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CareerRepository {

    private final List<Career> careers = new ArrayList<>();

    public CareerRepository() {
        careers.add(new Career("Tecnicatura Superior en Programación"));
        careers.add(new Career("Tecnicatura en Análisis de Sistemas"));
        careers.add(new Career("Licenciatura en Desarrollo de Software"));
    }

    public void save(Career career) {
        careers.add(career);
    }

    public List<Career> findAll() {
        return new ArrayList<>(careers);
    }

    public Optional<Career> findByName(String name) {
        for (Career career : careers) {
            if (career.getName() != null && career.getName().equalsIgnoreCase(name)) {
                return Optional.of(career);
            }
        }
        return Optional.empty();
    }
}
