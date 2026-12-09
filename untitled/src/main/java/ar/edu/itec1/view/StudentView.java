package ar.edu.itec1.view;

import ar.edu.itec1.controller.StudentController;
import ar.edu.itec1.model.entity.Career;
import ar.edu.itec1.model.entity.Student;
import ar.edu.itec1.model.entity.StudyPlan;

import java.util.List;

/**
 * Vista de Alumnos (Hito 1).
 */
public class StudentView extends ViewSupport {

    private final StudentController controller;

    public StudentView(ConsoleIO io, StudentController controller) {
        super(io);
        this.controller = controller;
    }

    public void show() {
        while (true) {
            renderMenu("ALUMNOS",
                    "1) Dar de alta un alumno",
                    "2) Listar alumnos",
                    "3) Buscar por DNI",
                    "4) Editar alumno",
                    "5) Eliminar alumno",
                    "0) Volver");
            int opcion = io.readInt("Opción: ", 0, 5);
            switch (opcion) {
                case 0 -> { return; }
                case 1 -> runOperation(this::create);
                case 2 -> runOperation(this::listAll);
                case 3 -> runOperation(this::findByDni);
                case 4 -> runOperation(this::update);
                case 5 -> runOperation(this::delete);
            }
        }
    }

    /** Alta: primero se eligen carrera y plan, después se cargan los datos personales. */
    private void create() {
        List<Career> carreras = controller.listCareers();
        if (carreras.isEmpty()) {
            io.println("\n(no hay carreras cargadas)");
            return;
        }

        io.println("\nCarreras:");
        for (int i = 0; i < carreras.size(); i++) {
            io.println("  " + (i + 1) + ") " + carreras.get(i).getName());
        }
        int opcionCarrera = io.readInt("Número de carrera (0 = cancelar): ", 0, carreras.size());
        if (opcionCarrera == 0) {
            io.println("Operación cancelada.");
            return;
        }
        Career carrera = carreras.get(opcionCarrera - 1);

        List<StudyPlan> planes = controller.listStudyPlans(carrera);
        if (planes.isEmpty()) {
            io.println("\n(la carrera no tiene planes de estudio cargados)");
            return;
        }

        io.println("\nPlanes de estudio:");
        for (int i = 0; i < planes.size(); i++) {
            io.println("  " + (i + 1) + ") " + describe(planes.get(i)));
        }
        int opcionPlan = io.readInt("Número de plan (0 = cancelar): ", 0, planes.size());
        if (opcionPlan == 0) {
            io.println("Operación cancelada.");
            return;
        }
        StudyPlan plan = planes.get(opcionPlan - 1);

        Student student = readStudent(null, false);
        Student creado = controller.create(student, carrera, plan);
        io.println("Alumno creado: " + describe(creado));
    }

    /** Listado completo. */
    private void listAll() {
        List<Student> alumnos = controller.listAll();
        io.println("\nAlumnos:");
        if (alumnos.isEmpty()) {
            io.println("  (sin registros)");
            return;
        }
        for (Student s : alumnos) io.println("  " + describe(s));
    }

    /** Búsqueda por DNI (dato único del alumno). */
    private void findByDni() {
        String dni = io.readLine("DNI a buscar: ");
        Student student = controller.findByDni(dni);
        io.println("\nAlumno encontrado:");
        io.println("  " + describe(student));
    }

    /**
     * Edición: se elige el alumno y se van pidiendo los campos.
     * Si se presiona ENTER en un campo, se conserva el valor actual.
     */
    private void update() {
        Student actual = elegirAlumno();
        if (actual == null) return;

        Student datos = readStudent(actual, true);
        controller.update(actual.getDni(), datos);
        io.println("Alumno actualizado.");
    }

    /** Baja con confirmación. */
    private void delete() {
        Student student = elegirAlumno();
        if (student == null) return;

        if (!confirm("¿Confirmar eliminación del alumno " + student.getDni() + "?")) {
            io.println("Eliminación cancelada.");
            return;
        }
        controller.delete(student.getDni());
        io.println("Alumno eliminado.");
    }

    /** Muestra la lista de alumnos numerada y devuelve el elegido (null si cancela). */
    private Student elegirAlumno() {
        List<Student> alumnos = controller.listAll();
        if (alumnos.isEmpty()) {
            io.println("\n(sin registros)");
            return null;
        }
        io.println("\nAlumnos:");
        for (int i = 0; i < alumnos.size(); i++) {
            io.println("  " + (i + 1) + ") " + describe(alumnos.get(i)));
        }

        int opcion = io.readInt("Número de alumno (0 = cancelar): ", 0, alumnos.size());
        if (opcion == 0) {
            io.println("Operación cancelada.");
            return null;
        }
        return alumnos.get(opcion - 1);
    }

    /** Pide los datos personales. Con "actual" != null, ENTER conserva el valor. */
    private Student readStudent(Student actual, boolean updating) {
        String firstName = askText("Nombre", actual == null ? null : actual.getFirstName(), updating);
        String lastName = askText("Apellido", actual == null ? null : actual.getLastName(), updating);
        String dni = askText("DNI", actual == null ? null : actual.getDni(), updating);
        String email = askText("Email", actual == null ? null : actual.getEmail(), updating);
        String phone = askText("Teléfono", actual == null ? null : actual.getPhoneNumber(), updating);
        return new Student(firstName, lastName, dni, email, phone);
    }

    private String askText(String etiqueta, String actual, boolean updating) {
        String mensaje = updating
                ? etiqueta + " [" + (actual == null ? "" : actual) + "]: "
                : etiqueta + ": ";
        String valor = io.readLine(mensaje);
        return valor.isBlank() && updating ? actual : valor;
    }

    private String describe(Student s) {
        String email = s.getEmail() == null ? "-" : s.getEmail();
        String telefono = s.getPhoneNumber() == null ? "-" : s.getPhoneNumber();
        return s.getDni() + " " + s.getLastName() + ", " + s.getFirstName()
                + " | " + email + " | " + telefono;
    }

    private String describe(StudyPlan p) {
        String carrera = p.getCareer() == null ? "-" : p.getCareer().getName();
        return p.getName() + " | Carrera: " + carrera;
    }
}
