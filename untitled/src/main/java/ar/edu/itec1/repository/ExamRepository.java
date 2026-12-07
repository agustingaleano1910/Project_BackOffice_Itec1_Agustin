package ar.edu.itec1.repository;

import ar.edu.itec1.model.entity.Exam;
import ar.edu.itec1.model.entity.SubjectSection;

import java.util.ArrayList;
import java.util.List;

public class ExamRepository {

    private final List<Exam> exams = new ArrayList<>();

    public void save(Exam exam) {
        exams.add(exam);
    }

    public List<Exam> findAll() {
        return new ArrayList<>(exams);
    }

    public List<Exam> findBySubjectSection(SubjectSection subjectSection) {
        List<Exam> result = new ArrayList<>();
        for (Exam exam : exams) {
            if (exam.getSubjectSection() != null && exam.getSubjectSection().equals(subjectSection)) {
                result.add(exam);
            }
        }
        return result;
    }

    public void update(Exam original, Exam nuevo) {
        int index = exams.indexOf(original);
        if (index != -1) {
            exams.set(index, nuevo);
        }
    }

    public boolean delete(Exam exam) {
        return exams.remove(exam);
    }
}
