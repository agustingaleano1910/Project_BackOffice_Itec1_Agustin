package ar.edu.itec1.view;

import ar.edu.itec1.controller.GradeController;
import ar.edu.itec1.model.entity.Exam;
import ar.edu.itec1.model.entity.Grade;
import ar.edu.itec1.model.entity.StudentEnrollment;

import java.util.List;

/**
 * Vista de Notas (Hito 5).
 */
public class GradeView extends ViewSupport {

    private final GradeController controller;

    public GradeView(ConsoleIO io, GradeController controller) {
        super(io);
        this.controller = controller;
    }

    public void show() {
        while (true) {
            renderMenu("NOTAS",
                    "1) Cargar nota",
                    "2) Listar notas",
                    "3) Editar nota",
                    "4) Eliminar nota",
                    "0) Volver");
            int opcion = io.readInt("Opción: ", 0, 4);
            switch (opcion) {
                case 0 -> { return; }
                case 1 -> runOperation(this::register);
                case 2 -> runOperation(this::listAll);
                case 3 -> runOperation(this::update);
                case 4 -> runOperation(this::delete);
            }
        }
    }

    /**
     * Carga: se elige la inscripción, un examen de su comisión y la nota.
     * Al guardar, el service recalcula el estado de la inscripción.
     */
    private void register() {
        StudentEnrollment enrollment = askEnrollment(controller.listEnrollments());
        if (enrollment == null) return;

        List<Exam> examenes = controller.listExams(enrollment.getSubjectSection());
        if (examenes.isEmpty()) {
            io.println("\n(la comisión no tiene exámenes cargados)");
            return;
        }
        io.println("\nExámenes de la comisión:");
        for (int i = 0; i < examenes.size(); i++) {
            io.println("  " + (i + 1) + ") " + describe(examenes.get(i)));
        }

        int opcion = io.readInt("Número de examen (0 = cancelar): ", 0, examenes.size());
        if (opcion == 0) {
            io.println("Operación cancelada.");
            return;
        }
        Exam exam = examenes.get(opcion - 1);

        Double valor = askValue(null);
        Grade grade = controller.register(enrollment, exam, valor);
        io.println("Nota registrada: " + describe(grade));
    }

    /** Listado completo. */
    private void listAll() {
        List<Grade> notas = controller.listAll();
        io.println("\nNotas:");
        if (notas.isEmpty()) {
            io.println("  (sin registros)");
            return;
        }
        for (Grade grade : notas) io.println("  " + describe(grade));
    }

    /** Edita el valor de una nota ya cargada. */
    private void update() {
        List<Grade> notas = controller.listAll();
        if (notas.isEmpty()) {
            io.println("\n(sin registros)");
            return;
        }
        io.println("\nNotas:");
        for (int i = 0; i < notas.size(); i++) {
            io.println("  " + (i + 1) + ") " + describe(notas.get(i)));
        }

        int opcion = io.readInt("Número de nota a editar (0 = cancelar): ", 0, notas.size());
        if (opcion == 0) {
            io.println("Operación cancelada.");
            return;
        }
        Grade actual = notas.get(opcion - 1);

        Double valor = askValue(actual.getValue());
        controller.update(actual, valor);
        io.println("Nota actualizada.");
    }

    /** Elimina una nota (el estado de la inscripción se recalcula). */
    private void delete() {
        List<Grade> notas = controller.listAll();
        if (notas.isEmpty()) {
            io.println("\n(sin registros)");
            return;
        }
        io.println("\nNotas:");
        for (int i = 0; i < notas.size(); i++) {
            io.println("  " + (i + 1) + ") " + describe(notas.get(i)));
        }

        int opcion = io.readInt("Número de nota a eliminar (0 = cancelar): ", 0, notas.size());
        if (opcion == 0) {
            io.println("Operación cancelada.");
            return;
        }
        Grade grade = notas.get(opcion - 1);

        if (!confirm("¿Confirmar eliminación de la nota " + grade.getValue() + "?")) {
            io.println("Eliminación cancelada.");
            return;
        }
        controller.delete(grade);
        io.println("Nota eliminada.");
    }

    /** Pide una nota válida entre 1 y 10; acepta coma o punto decimal. */
    private Double askValue(Double actual) {
        String mensaje = actual == null ? "Nota (1 a 10): " : "Nota (1 a 10) [" + actual + "]: ";
        while (true) {
            String valor = io.readLine(mensaje);
            if (valor.isBlank() && actual != null) return actual;
            try {
                double numero = Double.parseDouble(valor.replace(',', '.'));
                if (numero >= 1 && numero <= 10) return numero;
                io.println("La nota debe estar entre 1 y 10.");
            } catch (NumberFormatException e) {
                io.println("Ingrese un número válido.");
            }
        }
    }

    private String describe(Exam exam) {
        return exam.getType() + " | " + exam.getDate();
    }

    private String describe(Grade grade) {
        String examen = grade.getExam() == null ? "-"
                : grade.getExam().getType() + " (" + grade.getExam().getDate() + ")";
        return describeEnrollment(grade.getStudentEnrollment())
                + " | " + examen + " | Nota: " + grade.getValue();
    }
}
