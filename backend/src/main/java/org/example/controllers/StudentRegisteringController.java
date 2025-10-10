package org.example.controllers;

import org.example.entities.Student;
import org.example.services.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@Transactional
@RequestMapping("/student")
public class StudentRegisteringController
{
    private final StudentService studentService;

    public StudentRegisteringController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    @GetMapping("/add/{name}")
    public ResponseEntity<?> add(@PathVariable String name)
    {
        Student student = new Student();
        student.setName(name);
        student.setRegistrationNumber(0);

        studentService.addStudent(student);

        return ResponseEntity
            .ok(Map.of(
                "message", "Student deleted successfully",
                "name", student.getName()
            ));
    }

    @GetMapping("/delete/{id}")
    public ResponseEntity<?> remove(@PathVariable Long id) {

        boolean result = studentService.deleteStudent(id);

        if (result)
        {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "The student with id " + id + " was not found"));
        }
        else
        {
            return ResponseEntity
                .ok(Map.of(
                    "message", "Student deleted successfully",
                    "id", id
                ));
        }
    }

    @GetMapping("/all")
    public List<Student> getAll()
    {
        return studentService.listAll();
    }
}