package ar.edu.itec1.view;

import ar.edu.itec1.model.entity.Career;
import ar.edu.itec1.model.entity.ClassSchedule;
import ar.edu.itec1.model.entity.StudyPlan;
import ar.edu.itec1.model.entity.Subject;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.repository.CareerRepository;
import ar.edu.itec1.repository.ClassScheduleRepository;
import ar.edu.itec1.repository.StudyPlanRepository;
import ar.edu.itec1.repository.SubjectRepository;
import ar.edu.itec1.repository.SubjectSectionRepository;

import java.util.List;

/**
 * Vista de estructura académica (Hito 6).
 * Recorre: carreras -> planes -> materias -> comisiones -> horarios.
 * Es solo lectura, por eso usa los repositorios directamente.
 */
public class AcademicStructureView extends ViewSupport {

    private final CareerRepository careers;
    private final StudyPlanRepository studyPlans;
    private final SubjectRepository subjects;
    private final SubjectSectionRepository sections;
    private final ClassScheduleRepository schedules;

    public AcademicStructureView(ConsoleIO io,
                                 CareerRepository careers,
                                 StudyPlanRepository studyPlans,
                                 SubjectRepository subjects,
                                 SubjectSectionRepository sections,
                                 ClassScheduleRepository schedules) {
        super(io);
        this.careers = careers;
        this.studyPlans = studyPlans;
        this.subjects = subjects;
        this.sections = sections;
        this.schedules = schedules;
    }

    /** Imprime el árbol completo. El pause lo agrega la vista que lo llama. */
    public void show() {
        List<Career> carreras = careers.findAll();
        io.println("\nEstructura académica:");
        if (carreras.isEmpty()) {
            io.println("  (sin registros)");
            return;
        }

        List<StudyPlan> planes = studyPlans.findAll();
        List<Subject> materias = subjects.findAll();
        List<SubjectSection> comisiones = sections.findAll();

        for (Career carrera : carreras) {
            io.println("  Carrera: " + carrera.getName());
            printPlans(carrera, planes, materias, comisiones);
        }
    }

    /** Planes de una carrera, con sus materias. */
    private void printPlans(Career carrera, List<StudyPlan> planes,
                            List<Subject> materias, List<SubjectSection> comisiones) {
        boolean hayPlanes = false;
        for (StudyPlan plan : planes) {
            if (plan.getCareer() == null || !plan.getCareer().equals(carrera)) continue;

            hayPlanes = true;
            io.println("    Plan: " + plan.getName());
            printSubjects(plan, materias, comisiones);
        }
        if (!hayPlanes) io.println("    (sin planes)");
    }

    /** Materias de un plan, con sus comisiones. */
    private void printSubjects(StudyPlan plan, List<Subject> materias,
                               List<SubjectSection> comisiones) {
        boolean hayMaterias = false;
        for (Subject materia : materias) {
            if (materia.getStudyPlan() == null || !materia.getStudyPlan().equals(plan)) continue;

            hayMaterias = true;
            io.println("      Materia: " + materia.getName()
                    + " (Año " + materia.getYear() + ", Cuat. " + materia.getQuadrimester() + ")");
            printSections(materia, comisiones);
        }
        if (!hayMaterias) io.println("      (sin materias)");
    }

    /** Comisiones de una materia, con sus horarios. */
    private void printSections(Subject materia, List<SubjectSection> comisiones) {
        boolean hayComisiones = false;
        for (SubjectSection comision : comisiones) {
            if (comision.getSubject() == null || !comision.getSubject().equals(materia)) continue;

            hayComisiones = true;
            io.println("        Comisión: " + describeSection(comision));
            List<ClassSchedule> horarios = schedules.findBySubjectSection(comision);
            if (horarios.isEmpty()) io.println("          (sin horarios)");
            for (ClassSchedule horario : horarios) io.println("          - " + describeSchedule(horario));
        }
        if (!hayComisiones) io.println("        (sin comisiones)");
    }
}
