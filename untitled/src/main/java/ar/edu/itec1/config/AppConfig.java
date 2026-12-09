package ar.edu.itec1.config;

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

public class AppConfig {

    public void build() {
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
    }
}
