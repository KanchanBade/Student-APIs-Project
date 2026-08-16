package com.tka.service;

import com.tka.entity.Login;
import com.tka.entity.Student;
import com.tka.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;


    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public String login(Login login) {
        Student student = studentRepository.findByUsernameAndPassword(login.getUsername(),
                login.getPassword());

        if (student != null) {
            return "Login Successful";
        } else {
            return "Student not registered. Please register first.";
        }
    }


    public Student getStudentById(Integer id) {
        return studentRepository.getById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getByFullname(String fullname) {
        return studentRepository.getByFullname(fullname);
    }

    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }

    public Student getTopper() {
        List<Student> students = studentRepository.findAll();
        Student topper = students.get(0);

        for (Student student : students) {
            if (student.getPercentage() > topper.getPercentage()) {
                topper = student;
            }
        }
        return topper;
    }


    public Student getSecondTopper() {
        List<Student> students = studentRepository.findAll();

        Student topper = students.get(0);
        Student secondTopper = students.get(0);

        for (Student student : students) {

            if (student.getPercentage() > topper.getPercentage()) {
                secondTopper = topper;
                topper = student;
            }
            else if (student.getPercentage() > secondTopper.getPercentage()
                    && student.getPercentage() < topper.getPercentage()) {

                secondTopper = student;
            }
        }
        return secondTopper;
    }
}
