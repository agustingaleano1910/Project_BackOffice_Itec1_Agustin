package ar.edu.itec1.model.entity;

import java.util.ArrayList;
import java.util.List;



public class Student { //Alumno
    private Long id;
    
    private String firstName;
    private String lastName;
    private String dni;
    private String email;
    private String phoneNumber;

    private List<StudentCareer> studentCareers = new ArrayList<>();

    public void addStudentCareer(StudentCareer studentCareer) {
        studentCareers.add(studentCareer);
        studentCareer.setStudent(this);
    }

    public void removeStudentCareer(StudentCareer studentCareer) {
        studentCareers.remove(studentCareer);
        studentCareer.setStudent(null);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public List<StudentCareer> getStudentCareers() {
        return studentCareers;
    }

    public void setStudentCareers(List<StudentCareer> studentCareers) {
        this.studentCareers = studentCareers;
    }
}
