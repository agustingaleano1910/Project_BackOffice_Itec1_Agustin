package ar.edu.itec1.view;

import ar.edu.itec1.model.entity.ClassSchedule;
import ar.edu.itec1.model.entity.Student;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.model.entity.TimeSlot;
import ar.edu.itec1.model.enums.DayOfWeek;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;

/**
 * Base de las vistas de consola.
 * Acá viven solo las ayudas que usan todas las vistas: menú, manejo de errores,
 * lectura de fecha y confirmación, y los textos repetidos de alumno y comisión.
 */
public class ViewSupport {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    protected final ConsoleIO io;

    public ViewSupport(ConsoleIO io) {
        this.io = io;
    }

    /** Muestra el título con sus opciones, con una línea de separación. */
    protected void renderMenu(String titulo, String... opciones) {
        io.println("");
        io.println("=== " + titulo + " ===");
        for (String opcion : opciones) io.println("  " + opcion);
        io.println("");
    }

    /** Ejecuta una operación, muestra el mensaje de error si falla y pausa. */
    protected void runOperation(Runnable operacion) {
        try {
            operacion.run();
        } catch (ConsoleExitException e) {
            throw e;
        } catch (RuntimeException e) {
            io.println("Error: " + e.getMessage());
        }
        io.pause();
    }

    /** Pide una confirmación s/n y repite hasta recibir una respuesta válida. */
    protected boolean confirm(String mensaje) {
        while (true) {
            String valor = io.readLine(mensaje + " (s/n): ").toLowerCase(Locale.ROOT);
            if (valor.equals("s") || valor.equals("si") || valor.equals("sí")) return true;
            if (valor.equals("n") || valor.equals("no")) return false;
            io.println("Responda s o n.");
        }
    }

    /**
     * Pide una fecha dd/mm/aaaa.
     * Devuelve null si el usuario presiona ENTER sin escribir nada
     * (cada vista decide si eso significa "hoy" o "error").
     */
    protected LocalDate askDate(String mensaje) {
        while (true) {
            String valor = io.readLine(mensaje);
            if (valor.isBlank()) return null;
            try {
                return LocalDate.parse(valor, FORMATO_FECHA);
            } catch (DateTimeParseException e) {
                io.println("Fecha inválida. Use el formato dd/mm/aaaa.");
            }
        }
    }

    /** Texto de una comisión para listas. */
    protected String describeSection(SubjectSection s) {
        if (s == null) return "-";
        String materia = s.getSubject() == null ? "-" : s.getSubject().getName();
        String profe = s.getProfessor() == null ? "-" : s.getProfessor().getLastName();
        String cuatri = s.getQuadrimester() == null
                ? "-" : s.getQuadrimester().getYear() + "-" + s.getQuadrimester().getNumber();
        return materia + " | Prof: " + profe + " | Cuatrimestre " + cuatri;
    }

    /** Texto de una inscripción para listas. */
    protected String describeEnrollment(StudentEnrollment e) {
        if (e == null || e.getStudentCareer() == null || e.getStudentCareer().getStudent() == null
                || e.getSubjectSection() == null || e.getSubjectSection().getSubject() == null) {
            return "-";
        }
        Student alumno = e.getStudentCareer().getStudent();
        SubjectSection section = e.getSubjectSection();
        String cuatri = section.getQuadrimester() == null
                ? "-" : section.getQuadrimester().getYear() + "-" + section.getQuadrimester().getNumber();
        return alumno.getDni() + " " + alumno.getLastName()
                + " | " + section.getSubject().getName()
                + " | " + cuatri;
    }

    /** Estado de cursada, mostrando "-" mientras todavía no se calculó. */
    protected String describeStatus(StudentEnrollment e) {
        return e.getFinalState() == null ? "-" : e.getFinalState().name();
    }

    /**
     * Muestra las inscripciones numeradas y devuelve la elegida.
     * Devuelve null si no hay registros o si el usuario cancela con 0.
     */
    protected StudentEnrollment askEnrollment(List<StudentEnrollment> inscripciones) {
        if (inscripciones == null || inscripciones.isEmpty()) {
            io.println("\n(no hay inscripciones cargadas)");
            return null;
        }
        io.println("\nInscripciones:");
        for (int i = 0; i < inscripciones.size(); i++) {
            io.println("  " + (i + 1) + ") " + describeEnrollment(inscripciones.get(i)));
        }

        int opcion = io.readInt("Número de inscripción (0 = cancelar): ", 0, inscripciones.size());
        if (opcion == 0) {
            io.println("Operación cancelada.");
            return null;
        }
        return inscripciones.get(opcion - 1);
    }

    /** Texto de un horario: Lunes | 08:00-09:30 09:30-11:00. */
    protected String describeSchedule(ClassSchedule schedule) {
        StringBuilder texto = new StringBuilder(dayName(schedule.getDayOfWeek()));
        if (schedule.getTimeSlots() != null) {
            for (TimeSlot modulo : schedule.getTimeSlots()) {
                texto.append(" | ").append(modulo.getStartTime()).append("-").append(modulo.getEndTime());
            }
        }
        return texto.toString();
    }

    /** Nombre del día en castellano para mostrar en pantalla. */
    protected String dayName(DayOfWeek day) {
        if (day == null) return "-";
        return switch (day) {
            case MONDAY -> "Lunes";
            case TUESDAY -> "Martes";
            case WEDNESDAY -> "Miércoles";
            case THURSDAY -> "Jueves";
            case FRIDAY -> "Viernes";
            case SATURDAY -> "Sábado";
            case SUNDAY -> "Domingo";
        };
    }
}
