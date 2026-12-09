package ar.edu.itec1.view;

import ar.edu.itec1.controller.AttendanceController;
import ar.edu.itec1.model.entity.Attendance;
import ar.edu.itec1.model.entity.ClassSchedule;
import ar.edu.itec1.model.entity.StudentEnrollment;

import java.time.LocalDate;
import java.util.List;

/**
 * Vista de Asistencias (Hito 3).
 */
public class AttendanceView extends ViewSupport {

    private final AttendanceController controller;

    public AttendanceView(ConsoleIO io, AttendanceController controller) {
        super(io);
        this.controller = controller;
    }

    public void show() {
        while (true) {
            renderMenu("ASISTENCIAS",
                    "1) Registrar asistencia",
                    "2) Listar asistencias",
                    "3) Resumen y regularidad",
                    "4) Eliminar asistencia",
                    "0) Volver");
            int opcion = io.readInt("Opción: ", 0, 4);
            switch (opcion) {
                case 0 -> { return; }
                case 1 -> runOperation(this::register);
                case 2 -> runOperation(this::listAll);
                case 3 -> runOperation(this::summary);
                case 4 -> runOperation(this::delete);
            }
        }
    }

    /**
     * Registro: se elige la inscripción, el horario de esa comisión,
     * la fecha (ENTER = hoy) y si el alumno estuvo presente.
     */
    private void register() {
        StudentEnrollment enrollment = askEnrollment(controller.listEnrollments());
        if (enrollment == null) return;

        List<ClassSchedule> horarios = controller.listSchedules(enrollment.getSubjectSection());
        if (horarios.isEmpty()) {
            io.println("\n(la comisión no tiene horarios cargados)");
            return;
        }
        io.println("\nHorarios de la comisión:");
        for (int i = 0; i < horarios.size(); i++) {
            io.println("  " + (i + 1) + ") " + describeSchedule(horarios.get(i)));
        }

        int opcion = io.readInt("Número de horario (0 = cancelar): ", 0, horarios.size());
        if (opcion == 0) {
            io.println("Operación cancelada.");
            return;
        }
        ClassSchedule horario = horarios.get(opcion - 1);

        LocalDate fecha = askDate("Fecha (dd/mm/aaaa, ENTER = hoy): ");
        if (fecha == null) fecha = LocalDate.now();

        boolean presente = confirm("¿El alumno estuvo presente?");
        Attendance creada = controller.register(enrollment, horario, fecha, presente);

        io.println("Asistencia registrada: " + describe(creada));
    }

    /** Listado de todas las asistencias. */
    private void listAll() {
        List<Attendance> asistencias = controller.listAll();
        io.println("\nAsistencias:");
        if (asistencias.isEmpty()) {
            io.println("  (sin registros)");
            return;
        }
        for (Attendance asistencia : asistencias) io.println("  " + describe(asistencia));
    }

    /** Total, presentes, ausentes y porcentaje con la regla del 70%. */
    private void summary() {
        StudentEnrollment enrollment = askEnrollment(controller.listEnrollments());
        if (enrollment == null) return;

        long total = controller.countTotal(enrollment);
        long presentes = controller.countPresent(enrollment);

        io.println("\nResumen de la inscripción:");
        io.println("  Alumno: " + describeEnrollment(enrollment));
        io.println("  Total de clases: " + total);
        io.println("  Presentes: " + presentes + " | Ausentes: " + (total - presentes));
        io.println("  Porcentaje: " + String.format("%.2f", controller.percentage(enrollment)) + "%");
        io.println("  Regular (>= 70%): " + (controller.isRegular(enrollment) ? "SÍ" : "NO"));
    }

    /** Elimina una asistencia puntual. */
    private void delete() {
        List<Attendance> asistencias = controller.listAll();
        if (asistencias.isEmpty()) {
            io.println("\n(sin registros)");
            return;
        }
        io.println("\nAsistencias:");
        for (int i = 0; i < asistencias.size(); i++) {
            io.println("  " + (i + 1) + ") " + describe(asistencias.get(i)));
        }

        int opcion = io.readInt("Número de asistencia a eliminar (0 = cancelar): ", 0, asistencias.size());
        if (opcion == 0) {
            io.println("Operación cancelada.");
            return;
        }
        Attendance asistencia = asistencias.get(opcion - 1);

        if (!confirm("¿Confirmar eliminación de la asistencia del " + asistencia.getDate() + "?")) {
            io.println("Eliminación cancelada.");
            return;
        }
        controller.delete(asistencia);
        io.println("Asistencia eliminada.");
    }

    /** Texto de una asistencia para listas. */
    private String describe(Attendance asistencia) {
        String estado = Boolean.TRUE.equals(asistencia.getPresent()) ? "Presente" : "Ausente";
        return asistencia.getDate() + " | " + estado
                + " | " + describeEnrollment(asistencia.getStudentEnrollment());
    }
}
