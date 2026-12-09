package ar.edu.itec1.view;

import ar.edu.itec1.controller.AttendanceController;
import ar.edu.itec1.controller.GradeController;
import ar.edu.itec1.controller.StudentEnrollmentController;
import ar.edu.itec1.model.entity.Grade;
import ar.edu.itec1.model.entity.StudentEnrollment;

import java.util.List;

/**
 * Vista de consulta del Hito 6.
 * Junta datos de las 5 entidades principales sin agregar reglas nuevas:
 * solo lee los catálogos y los servicios de los hitos anteriores.
 */
public class QueryView extends ViewSupport {

    private final StudentEnrollmentController enrollmentController;
    private final AttendanceController attendanceController;
    private final GradeController gradeController;
    private final AcademicStructureView academicStructureView;

    public QueryView(ConsoleIO io,
                     StudentEnrollmentController enrollmentController,
                     AttendanceController attendanceController,
                     GradeController gradeController,
                     AcademicStructureView academicStructureView) {
        super(io);
        this.enrollmentController = enrollmentController;
        this.attendanceController = attendanceController;
        this.gradeController = gradeController;
        this.academicStructureView = academicStructureView;
    }

    public void show() {
        while (true) {
            renderMenu("CONSULTAS CLAVE",
                    "1) Ficha de inscripción (detalle, asistencias y notas)",
                    "2) Estructura académica completa",
                    "0) Volver");
            int opcion = io.readInt("Opción: ", 0, 2);
            switch (opcion) {
                case 0 -> { return; }
                case 1 -> runOperation(this::showEnrollmentDetail);
                case 2 -> runOperation(academicStructureView::show);
            }
        }
    }

    /** Detalle completo de una inscripción: alumno, comisión, estado, asistencia y notas. */
    private void showEnrollmentDetail() {
        StudentEnrollment enrollment = askEnrollment(enrollmentController.listAll());
        if (enrollment == null) return;

        io.println("\nInscripción:");
        io.println("  Alumno: " + alumnoDe(enrollment));
        io.println("  Comisión: " + describeSection(enrollment.getSubjectSection()));
        io.println("  Estado: " + describeStatus(enrollment)
                + " | Nota final: " + (enrollment.getFinalGrade() == null ? "-" : enrollment.getFinalGrade()));

        long total = attendanceController.countTotal(enrollment);
        long presentes = attendanceController.countPresent(enrollment);
        io.println("\n  Asistencias: total " + total + " | presentes " + presentes
                + " | " + String.format("%.2f", attendanceController.percentage(enrollment)) + "%"
                + " | regular: " + (attendanceController.isRegular(enrollment) ? "SÍ" : "NO"));

        io.println("\n  Notas:");
        List<Grade> notas = gradeController.listByEnrollment(enrollment);
        if (notas.isEmpty()) {
            io.println("    (sin notas)");
        } else {
            for (Grade nota : notas) {
                String examen = nota.getExam() == null ? "-"
                        : nota.getExam().getType() + " (" + nota.getExam().getDate() + ")";
                io.println("    - " + examen + ": " + nota.getValue());
            }
        }
    }

    private String alumnoDe(StudentEnrollment e) {
        if (e.getStudentCareer() == null || e.getStudentCareer().getStudent() == null) return "-";
        return e.getStudentCareer().getStudent().getFullName()
                + " (DNI: " + e.getStudentCareer().getStudent().getDni() + ")";
    }
}
