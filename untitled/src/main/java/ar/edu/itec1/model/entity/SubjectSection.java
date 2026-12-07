package ar.edu.itec1.model.entity;

import java.util.Objects;

public class SubjectSection { //ComisionMateria

    // --- Relaciones (Atributos asociativos) ---

    private Subject subject;

    private Professor professor;

    private Quadrimester quadrimester;

    public SubjectSection(Subject subject, Professor professor, Quadrimester quadrimester) {
        if (subject == null) {
            throw new IllegalArgumentException("La materia no puede ser null");
        }
        this.subject = subject;
        this.professor = professor;
        this.quadrimester = quadrimester;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        if (subject == null) {
            throw new IllegalArgumentException("La materia no puede ser null");
        }
        this.subject = subject;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Quadrimester getQuadrimester() {
        return quadrimester;
    }

    public void setQuadrimester(Quadrimester quadrimester) {
        this.quadrimester = quadrimester;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SubjectSection)) return false;
        SubjectSection that = (SubjectSection) o;
        return Objects.equals(subject, that.subject) && Objects.equals(quadrimester, that.quadrimester);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subject, quadrimester);
    }

    @Override
    public String toString() {
        return subject + " - " + professor + " - " + quadrimester;
    }
}
