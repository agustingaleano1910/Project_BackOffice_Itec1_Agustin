package ar.edu.itec1.view;

import ar.edu.itec1.controller.StudentEnrollmentController;
import ar.edu.itec1.model.entity.StudentCareer;
import ar.edu.itec1.model.entity.StudentEnrollment;
import ar.edu.itec1.model.entity.SubjectSection;

import java.util.List;

/**
 * Vista de Inscripciones (Hito 2).
 * Recibe su propio controller: no conoce los demás módulos.
 */
public class EnrollmentView extends ViewSupport {

    private final StudentEnrollmentController controller;

    public EnrollmentView(ConsoleIO io, StudentEnrollmentController controller) {
        super(io);
        this.controller = controller;
    }

    /** Bucle del submenú: cada opción se ejecuta con manejo de errores y pausa. */
    public void show() {
        while (true) {
            renderMenu("INSCRIPCIONES",
                    "1) Inscribir alumno en comisión",
                    "2) Listar inscripciones",
                    "3) Ver detalle de una inscripción",
                    "4) Desinscribir",
                    "0) Volver");
            int opcion = io.readInt("Opción: ", 0, 4);
            switch (opcion) {
                case 0 -> { return; }
                case 1 -> runOperation(this::enroll);
                case 2 -> runOperation(this::listAll);
                case 3 -> runOperation(this::showDetail);
                case 4 -> runOperation(this::unenroll);
            }
        }
    }

    /**
     * Guía al usuario: primero muestra los vínculos alumno-carrera, después
     * las comisiones y por último pide elegir una de cada lista.
     */
    private void enroll() {
        List<StudentCareer> vinculos = controller.listStudentCareers();
        if (vinculos.isEmpty()) {
            io.println("\n(no hay vínculos alumno-carrera cargados)");
            return;
        }

        io.println("\nVínculos alumno-carrera:");
        for (int i = 0; i < vinculos.size(); i++) {
            io.println("  " + (i + 1) + ") " + describe(vinculos.get(i)));
        }
        int opcionVinculo = io.readInt("Número de vínculo (0 = cancelar): ", 0, vinculos.size());
        if (opcionVinculo == 0) {
            io.println("Operación cancelada.");
            return;
        }
        StudentCareer vinculo = vinculos.get(opcionVinculo - 1);

        List<SubjectSection> comisiones = controller.listSections();
        if (comisiones.isEmpty()) {
            io.println("\n(no hay comisiones cargadas)");
            return;
        }

        io.println("\nComisiones:");
        for (int i = 0; i < comisiones.size(); i++) {
            io.println("  " + (i + 1) + ") " + describeSection(comisiones.get(i)));
        }
        int opcionComision = io.readInt("Número de comisión (0 = cancelar): ", 0, comisiones.size());
        if (opcionComision == 0) {
            io.println("Operación cancelada.");
            return;
        }
        SubjectSection comision = comisiones.get(opcionComision - 1);

        StudentEnrollment creada = controller.enroll(vinculo, comision);
        io.println("Inscripción creada: " + describe(creada));
    }

    /** Lista todas las inscripciones. */
    private void listAll() {
        List<StudentEnrollment> inscripciones = controller.listAll();
        io.println("\nInscripciones:");
        if (inscripciones.isEmpty()) {
            io.println("  (sin registros)");
            return;
        }
        for (StudentEnrollment e : inscripciones) io.println("  " + describe(e));
    }

    /** Muestra el detalle de una inscripción elegida de la lista. */
    private void showDetail() {
        StudentEnrollment enrollment = elegirInscripcion("Número de inscripción a ver (0 = cancelar): ");
        if (enrollment == null) return;

        io.println("\nDetalle de la inscripción:");
        io.println("  Alumno: " + alumnoDe(enrollment));
        io.println("  Comisión: " + comisionDe(enrollment));
        io.println("  Estado: " + describeStatus(enrollment));
        io.println("  Nota final: " + (enrollment.getFinalGrade() == null ? "-" : enrollment.getFinalGrade()));
    }

    /**
     * Pide la inscripción a eliminar y confirma antes de borrar.
     * El service rechaza la operación si hay asistencias o notas.
     */
    private void unenroll() {
        StudentEnrollment enrollment = elegirInscripcion(
                "Número de inscripción a eliminar (0 = cancelar): ");
        if (enrollment == null) return;

        if (!confirm("¿Confirmar eliminación de la inscripción " + describeEnrollment(enrollment) + "?")) {
            io.println("Eliminación cancelada.");
            return;
        }
        controller.unenroll(enrollment);
        io.println("Inscripción eliminada.");
    }

    /** Muestra las inscripciones numeradas y devuelve la elegida (null si cancela). */
    private StudentEnrollment elegirInscripcion(String mensaje) {
        List<StudentEnrollment> inscripciones = controller.listAll();
        if (inscripciones.isEmpty()) {
            io.println("\n(sin registros)");
            return null;
        }
        io.println("\nInscripciones:");
        for (int i = 0; i < inscripciones.size(); i++) {
            io.println("  " + (i + 1) + ") " + describe(inscripciones.get(i)));
        }
        int opcion = io.readInt(mensaje, 0, inscripciones.size());
        if (opcion == 0) {
            io.println("Operación cancelada.");
            return null;
        }
        return inscripciones.get(opcion - 1);
    }

    /** Texto de un vínculo alumno-carrera para mostrarlo en la lista. */
    private String describe(StudentCareer sc) {
        String alumno = sc.getStudent() == null
                ? "-" : sc.getStudent().getDni() + " " + sc.getStudent().getLastName();
        String carrera = sc.getCareer() == null ? "-" : sc.getCareer().getName();
        String plan = sc.getStudyPlan() == null ? "-" : sc.getStudyPlan().getName();
        return alumno + " | " + carrera + " | " + plan;
    }

    /** Texto de una inscripción para mostrarla en la lista. */
    private String describe(StudentEnrollment e) {
        return describeEnrollment(e) + " | " + describeStatus(e)
                + " | Nota: " + (e.getFinalGrade() == null ? "-" : e.getFinalGrade());
    }

    /** Nombre del alumno de una inscripción, sin romper si falta el dato. */
    private String alumnoDe(StudentEnrollment e) {
        if (e.getStudentCareer() == null || e.getStudentCareer().getStudent() == null) return "-";
        return e.getStudentCareer().getStudent().getDni() + " "
                + e.getStudentCareer().getStudent().getLastName();
    }

    /** Materia, profesor y cuatrimestre de una inscripción, sin romper si falta el dato. */
    private String comisionDe(StudentEnrollment e) {
        if (e.getSubjectSection() == null) return "-";
        return describeSection(e.getSubjectSection());
    }
}
