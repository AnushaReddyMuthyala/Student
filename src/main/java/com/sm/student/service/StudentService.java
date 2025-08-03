package com.sm.student.service;

import com.sm.student.entity.Student;
import com.sm.student.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    public Student saveStudent(Student student) {
        return studentRepo.save(student);
    }

    public List<Student> saveStudents(List<Student> students) {
        return studentRepo.saveAll(students);
    }

    public Student getById(int id) {
        return studentRepo.findById(id).orElse(null);
    }

    public Student getStudentByName(String firstName) {
        return studentRepo.findByFirstName(firstName);
    }

    public List<Student> getStudents() {
        return studentRepo.findAll();
    }

    public String deleteById(int id) {
        studentRepo.deleteById(id);
        return "removed the student with id " + id;
    }

    public Student updateStudent(Student student) {
        return studentRepo.findById(student.getId())
                .map(existingStudent -> {
                    existingStudent.setFirstName(student.getFirstName());
                    existingStudent.setLastName(student.getLastName());
                    existingStudent.setEmail(student.getEmail());
                    existingStudent.setAddress(student.getAddress());
                    existingStudent.setDepartment(student.getDepartment());
                    existingStudent.setDob(student.getDob());
                    return studentRepo.save(existingStudent);
                })
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + student.getId()));
    }
}
