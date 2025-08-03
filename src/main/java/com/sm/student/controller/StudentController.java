package com.sm.student.controller;

import com.sm.student.entity.Student;
import com.sm.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService studentService;

    @PostMapping(path="/saveStudent")
    public Student addStudent(@RequestBody Student student)
    {
        return studentService.saveStudent(student);
    }
    @GetMapping("/getStudentById/{id}")
    public Student getStudentById(@PathVariable int id)
    {
        return studentService.getById(id);
    }
    @GetMapping("/getStudentByName/{firstName}")
    public  Student getStudentByName(@PathVariable String firstName)
    {
        return studentService.getStudentByName(firstName);
    }
    @GetMapping("/getStudents")
    public List<Student> getStudents() {
        return studentService.getStudents();
    }
    @DeleteMapping("/deleteByid/{id}")
    public String deleteById(@PathVariable int id) {
        return studentService.deleteById(id);

    }
    @PutMapping("/updateStudent")//@RequestBody to tell Spring to parse JSON into the Student object.
    public Student updateStudent(@RequestBody Student student) {
        return studentService.updateStudent(student);
    }
}
