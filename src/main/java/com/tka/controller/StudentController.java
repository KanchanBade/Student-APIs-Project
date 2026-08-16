package com.tka.controller;

import com.tka.entity.Login;
import com.tka.entity.Student;
import com.tka.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/")
    public String student(){
        return "View Student APIs!!";
    }

    @PostMapping("/register")
    public Student addStudent(@RequestBody Student student){
        return studentService.addStudent(student);
    }

    @PostMapping("/login")
    public String login(@RequestBody Login login) {
        return studentService.login(login);
    }

    @GetMapping("/get-by-id/{id}")
    public Student getStudentById(@PathVariable Integer id){
        return studentService.getStudentById(id);
    }

    @GetMapping("/get-all-students")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/get-student-by-fullName/{fullname}")
    public Student getByFullname(@PathVariable String fullname) {
        return studentService.getByFullname(fullname);
    }

    @DeleteMapping("/detele-student/{id}")
    public String deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return "Deleted Successfully!!";
    }

    @GetMapping("/get-topper")
    public Student getTopper() {
        return studentService.getTopper();
    }

    @GetMapping("/get-second-topper")
    public Student getSecondTopper() {
        return studentService.getSecondTopper();
    }
}
