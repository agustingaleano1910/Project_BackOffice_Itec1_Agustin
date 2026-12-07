package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.ClassSchedule;
import ar.edu.itec1.model.entity.SubjectSection;
import ar.edu.itec1.model.entity.TimeSlot;
import ar.edu.itec1.model.enums.DayOfWeek;

import java.util.ArrayList;
import java.util.List;

public class ClassScheduleRepository {

    private final List<ClassSchedule> classSchedules = new ArrayList<>();

    public ClassScheduleRepository(SubjectSectionRepository subjectSectionRepository,
                                   TimeSlotRepository timeSlotRepository) {
        SubjectSection programacion1 = subjectSectionRepository.findBySubjectName("Programación I").orElseThrow();
        SubjectSection baseDeDatos = subjectSectionRepository.findBySubjectName("Base de Datos").orElseThrow();
        SubjectSection programacion2 = subjectSectionRepository.findBySubjectName("Programación II").orElseThrow();

        TimeSlot primero = timeSlotRepository.findByNumber(1).orElseThrow();
        TimeSlot segundo = timeSlotRepository.findByNumber(2).orElseThrow();
        TimeSlot tercero = timeSlotRepository.findByNumber(3).orElseThrow();

        ClassSchedule lunes = new ClassSchedule(DayOfWeek.MONDAY, programacion1);
        lunes.getTimeSlots().add(primero);
        classSchedules.add(lunes);

        ClassSchedule miercoles = new ClassSchedule(DayOfWeek.WEDNESDAY, baseDeDatos);
        miercoles.getTimeSlots().add(segundo);
        classSchedules.add(miercoles);

        ClassSchedule viernes = new ClassSchedule(DayOfWeek.FRIDAY, programacion2);
        viernes.getTimeSlots().add(tercero);
        classSchedules.add(viernes);
    }

    public void save(ClassSchedule classSchedule) {
        classSchedules.add(classSchedule);
    }

    public List<ClassSchedule> findAll() {
        return new ArrayList<>(classSchedules);
    }

    public List<ClassSchedule> findBySubjectSection(SubjectSection subjectSection) {
        List<ClassSchedule> result = new ArrayList<>();
        for (ClassSchedule classSchedule : classSchedules) {
            if (classSchedule.getSubjectSection() != null
                    && classSchedule.getSubjectSection().equals(subjectSection)) {
                result.add(classSchedule);
            }
        }
        return result;
    }
}
