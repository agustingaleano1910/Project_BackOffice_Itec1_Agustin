package ar.edu.itec1.view;

import ar.edu.itec1.controller.ExamController;
import ar.edu.itec1.model.entity.Exam;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.model.enums.EvaluationType;

import java.time.LocalDate;
import java.util.List;

/**
 * Vista de Exámenes (Hito 4).
 */
public class ExamView extends ViewSupport {

    private final ExamController controller;

    public ExamView(ConsoleIO io, ExamController controller) {
        super(io);
        this.controller = controller;
    }

    public void show() {
        while (true) {
            renderMenu("EXÁMENES",
                    "1) Crear examen",
                    "2) Listar exámenes",
                    "3) Eliminar examen",
                    "0) Volver");
            int opcion = io.readInt("Opción: ", 0, 3);
            switch (opcion) {
                case 0 -> { return; }
                case 1 -> runOperation(this::create);
                case 2 -> runOperation(this::listAll);
                case 3 -> runOperation(this::delete);
            }
        }
    }

    /**
     * Creación: comisión, tipo de evaluación y fecha.
     * La fecha puede ser futura (los exámenes se programan con anticipación).
     */
    private void create() {
        List<SubjectSection> comisiones = controller.listSections();
        if (comisiones.isEmpty()) {
            io.println("\n(no hay comisiones cargadas)");
            return;
        }
        io.println("\nComisiones:");
        for (int i = 0; i < comisiones.size(); i++) {
            io.println("  " + (i + 1) + ") " + describeSection(comisiones.get(i)));
        }

        int opcion = io.readInt("Número de comisión (0 = cancelar): ", 0, comisiones.size());
        if (opcion == 0) {
            io.println("Operación cancelada.");
            return;
        }
        SubjectSection comision = comisiones.get(opcion - 1);

        EvaluationType tipo = askType();
        if (tipo == null) {
            io.println("Operación cancelada.");
            return;
        }

        LocalDate fecha = askDate("Fecha del examen (dd/mm/aaaa): ");
        if (fecha == null) {
            io.println("La fecha del examen es obligatoria.");
            return;
        }

        Exam exam = controller.create(comision, tipo, fecha);
        io.println("Examen creado: " + describe(exam));
    }

    /** Listado agrupado por cuatrimestre. */
    private void listAll() {
        List<Exam> examenes = controller.listAll();
        io.println("\nExámenes:");
        if (examenes.isEmpty()) {
            io.println("  (sin registros)");
            return;
        }

        String cuatrimestreActual = null;
        for (Exam exam : examenes) {
            String cuatrimestre = quadrimesterOf(exam.getSubjectSection());
            if (!cuatrimestre.equals(cuatrimestreActual)) {
                io.println("  Cuatrimestre " + cuatrimestre + ":");
                cuatrimestreActual = cuatrimestre;
            }
            io.println("    " + describe(exam));
        }
    }

    /** Elimina un examen (el service rechaza si tiene notas). */
    private void delete() {
        List<Exam> examenes = controller.listAll();
        if (examenes.isEmpty()) {
            io.println("\n(sin registros)");
            return;
        }
        io.println("\nExámenes:");
        for (int i = 0; i < examenes.size(); i++) {
            io.println("  " + (i + 1) + ") " + describe(examenes.get(i)));
        }

        int opcion = io.readInt("Número de examen a eliminar (0 = cancelar): ", 0, examenes.size());
        if (opcion == 0) {
            io.println("Operación cancelada.");
            return;
        }
        Exam exam = examenes.get(opcion - 1);

        if (!confirm("¿Confirmar eliminación del examen " + describe(exam) + "?")) {
            io.println("Eliminación cancelada.");
            return;
        }
        controller.delete(exam);
        io.println("Examen eliminado.");
    }

    /** Menú numérico de tipos de evaluación. */
    private EvaluationType askType() {
        io.println("\nTipos de evaluación:");
        io.println("  1) TP");
        io.println("  2) PARCIAL");
        io.println("  3) RECUPERATORIO");
        io.println("  4) FINAL");
        int opcion = io.readInt("Tipo (0 = cancelar): ", 0, 4);
        return switch (opcion) {
            case 0 -> null;
            case 1 -> EvaluationType.TP;
            case 2 -> EvaluationType.PARCIAL;
            case 3 -> EvaluationType.RECUPERATORIO;
            default -> EvaluationType.FINAL;
        };
    }

    private String describe(Exam exam) {
        SubjectSection section = exam.getSubjectSection();
        String materia = section == null || section.getSubject() == null
                ? "-" : section.getSubject().getName();
        return materia + " | " + exam.getType() + " | " + exam.getDate();
    }

    private String quadrimesterOf(SubjectSection section) {
        if (section == null || section.getQuadrimester() == null) return "-";
        return section.getQuadrimester().getYear() + "-" + section.getQuadrimester().getNumber();
    }
}
