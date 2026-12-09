package ar.edu.itec1.view;

/**
 * Menú principal: una opción por hito.
 */
public class MainMenuView extends ViewSupport {

    private final StudentView studentView;
    private final EnrollmentView enrollmentView;
    private final AttendanceView attendanceView;
    private final ExamView examView;
    private final GradeView gradeView;
    private final QueryView queryView;

    public MainMenuView(ConsoleIO io,
                        StudentView studentView,
                        EnrollmentView enrollmentView,
                        AttendanceView attendanceView,
                        ExamView examView,
                        GradeView gradeView,
                        QueryView queryView) {
        super(io);
        this.studentView = studentView;
        this.enrollmentView = enrollmentView;
        this.attendanceView = attendanceView;
        this.examView = examView;
        this.gradeView = gradeView;
        this.queryView = queryView;
    }

    public void show() {
        while (true) {
            renderMenu("MENÚ PRINCIPAL",
                    "1) Alumnos",
                    "2) Inscripciones",
                    "3) Asistencias",
                    "4) Exámenes",
                    "5) Notas",
                    "6) Consultas clave",
                    "0) Salir");
            int opcion = io.readInt("Opción: ", 0, 6);
            switch (opcion) {
                case 0 -> {
                    io.println("Hasta luego.");
                    return;
                }
                case 1 -> studentView.show();
                case 2 -> enrollmentView.show();
                case 3 -> attendanceView.show();
                case 4 -> examView.show();
                case 5 -> gradeView.show();
                case 6 -> queryView.show();
            }
        }
    }
}
