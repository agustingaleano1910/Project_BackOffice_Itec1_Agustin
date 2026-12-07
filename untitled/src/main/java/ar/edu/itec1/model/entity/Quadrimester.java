package ar.edu.itec1.model.entity;

import java.time.LocalDate;
import java.util.Objects;

public class Quadrimester { //Cuatrimestre

    private Integer year;
    private Integer number;
    private LocalDate startDate;
    private LocalDate endDate;

    public Quadrimester(Integer year, Integer number, LocalDate startDate, LocalDate endDate) {
        if (year == null) {
            throw new IllegalArgumentException("El año no puede ser null");
        }
        if (number == null) {
            throw new IllegalArgumentException("El número de cuatrimestre no puede ser null");
        }
        this.year = year;
        this.number = number;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        if (year == null) {
            throw new IllegalArgumentException("El año no puede ser null");
        }
        this.year = year;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        if (number == null) {
            throw new IllegalArgumentException("El número de cuatrimestre no puede ser null");
        }
        this.number = number;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Quadrimester)) return false;
        Quadrimester quadrimester = (Quadrimester) o;
        return Objects.equals(year, quadrimester.year) && Objects.equals(number, quadrimester.number);
    }

    @Override
    public int hashCode() {
        return Objects.hash(year, number);
    }

    @Override
    public String toString() {
        return year + "/" + number;
    }
}
