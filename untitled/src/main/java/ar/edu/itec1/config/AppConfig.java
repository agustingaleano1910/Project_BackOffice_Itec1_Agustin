package ar.edu.itec1.config;

import ar.edu.itec1.controller.AttendanceController;
import ar.edu.itec1.controller.ExamController;
import ar.edu.itec1.controller.GradeController;
import ar.edu.itec1.controller.StudentController;
import ar.edu.itec1.controller.StudentEnrollmentController;
import ar.edu.itec1.repository.AttendanceRepository;
import ar.edu.itec1.repository.CareerRepository;
import ar.edu.itec1.repository.ClassScheduleRepository;
import ar.edu.itec1.repository.ExamRepository;
import ar.edu.itec1.repository.GradeRepository;
import ar.edu.itec1.repository.ProfessorRepository;
import ar.edu.itec1.repository.QuadrimesterRepository;
import ar.edu.itec1.repository.StudentCareerRepository;
import ar.edu.itec1.repository.StudentEnrollmentRepository;
import ar.edu.itec1.repository.StudentRepository;
import ar.edu.itec1.repository.StudyPlanRepository;
import ar.edu.itec1.repository.SubjectRepository;
import ar.edu.itec1.repository.SubjectSectionRepository;
import ar.edu.itec1.repository.TimeSlotRepository;
import ar.edu.itec1.service.AttendanceService;
import ar.edu.itec1.service.ExamService;
import ar.edu.itec1.service.GradeService;
import ar.edu.itec1.service.StudentEnrollmentService;
import ar.edu.itec1.service.StudentService;
import ar.edu.itec1.service.impl.AttendanceServiceImpl;
import ar.edu.itec1.service.impl.ExamServiceImpl;
import ar.edu.itec1.service.impl.GradeServiceImpl;
import ar.edu.itec1.service.impl.StudentEnrollmentServiceImpl;
import ar.edu.itec1.service.impl.StudentServiceImpl;
import ar.edu.itec1.view.AcademicStructureView;
import ar.edu.itec1.view.AttendanceView;
import ar.edu.itec1.view.ConsoleIO;
import ar.edu.itec1.view.EnrollmentView;
import ar.edu.itec1.view.ExamView;
import ar.edu.itec1.view.GradeView;
import ar.edu.itec1.view.MainMenuView;
import ar.edu.itec1.view.QueryView;
import ar.edu.itec1.view.StudentView;

/**
 * Única raíz de composición: conoce repositorios, services, controllers y vistas.
 * El resto de las capas solo depende de la capa inmediatamente inferior.
 */
public class AppConfig {

    public MainMenuView build() {
        CareerRepository careerRepository = new CareerRepository();
        ProfessorRepository professorRepository = new ProfessorRepository();
        StudentRepository studentRepository = new StudentRepository();
        QuadrimesterRepository quadrimesterRepository = new QuadrimesterRepository();
        TimeSlotRepository timeSlotRepository = new TimeSlotRepository();

        StudyPlanRepository studyPlanRepository = new StudyPlanRepository(careerRepository);
        SubjectRepository subjectRepository = new SubjectRepository(studyPlanRepository);
        StudentCareerRepository studentCareerRepository = new StudentCareerRepository(
                studentRepository, careerRepository);
        SubjectSectionRepository subjectSectionRepository = new SubjectSectionRepository(
                subjectRepository, professorRepository, quadrimesterRepository);
        ClassScheduleRepository classScheduleRepository = new ClassScheduleRepository(
                subjectSectionRepository, timeSlotRepository);
        StudentEnrollmentRepository studentEnrollmentRepository = new StudentEnrollmentRepository(
                studentCareerRepository, subjectSectionRepository);

        ExamRepository examRepository = new ExamRepository();
        AttendanceRepository attendanceRepository = new AttendanceRepository();
        GradeRepository gradeRepository = new GradeRepository();

        StudentService studentService = new StudentServiceImpl(
                studentRepository, studentCareerRepository, studentEnrollmentRepository);
        StudentEnrollmentService studentEnrollmentService = new StudentEnrollmentServiceImpl(
                studentEnrollmentRepository, classScheduleRepository, attendanceRepository, gradeRepository);
        AttendanceService attendanceService = new AttendanceServiceImpl(attendanceRepository);
        ExamService examService = new ExamServiceImpl(examRepository, gradeRepository);
        GradeService gradeService = new GradeServiceImpl(gradeRepository, attendanceService);

        StudentController studentController = new StudentController(
                studentService, careerRepository, studyPlanRepository);
        StudentEnrollmentController enrollmentController = new StudentEnrollmentController(
                studentEnrollmentService, studentCareerRepository, subjectSectionRepository);
        AttendanceController attendanceController = new AttendanceController(
                attendanceService, studentEnrollmentService, classScheduleRepository);
        ExamController examController = new ExamController(examService, subjectSectionRepository);
        GradeController gradeController = new GradeController(
                gradeService, studentEnrollmentService, examService);

        ConsoleIO io = new ConsoleIO();
        AcademicStructureView academicStructureView = new AcademicStructureView(
                io, careerRepository, studyPlanRepository, subjectRepository,
                subjectSectionRepository, classScheduleRepository);
        StudentView studentView = new StudentView(io, studentController);
        EnrollmentView enrollmentView = new EnrollmentView(io, enrollmentController);
        AttendanceView attendanceView = new AttendanceView(io, attendanceController);
        ExamView examView = new ExamView(io, examController);
        GradeView gradeView = new GradeView(io, gradeController);
        QueryView queryView = new QueryView(
                io, enrollmentController, attendanceController, gradeController, academicStructureView);

        return new MainMenuView(io, studentView, enrollmentView, attendanceView,
                examView, gradeView, queryView);
    }
}
