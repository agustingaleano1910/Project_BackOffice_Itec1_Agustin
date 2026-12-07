package ar.edu.itec1.model.entity;

import java.util.Objects;

public class Career { //Carrera

    private String name;

    public Career(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre de la carrera no puede ser nulo o vacío");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("El nombre de la carrera no puede ser nulo o vacío");
        }
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Career)) return false;
        Career career = (Career) o;
        return Objects.equals(name, career.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return name;
    }
}
