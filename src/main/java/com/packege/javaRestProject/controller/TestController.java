package com.packege.javaRestProject.controller;

import com.packege.javaRestProject.entity.Student;
import com.packege.javaRestProject.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * The type Test controller.
 */
@RestController
@RequestMapping("/api/students")
public class TestController {

    @Autowired
    private TestService testService;

    /**
     * Add student response entity.
     *
     * @param student the student
     * @return the response entity
     */
    @PostMapping
    public ResponseEntity addStudent(@RequestBody Student student) {
        return testService.addStudent(student);
    }

    /**
     * Gets student.
     *
     * @param id the id
     * @return the student
     */
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable(required = false) Integer id) {
        return testService.getStudent(id);
    }

    /**
     * Gets students.
     *
     * @return the students
     */
    @GetMapping
    public ResponseEntity<List<Student>> getStudents() {
        return testService.getStudents();
    }

    /**
     * Update student response entity.
     *
     * @param id             the id
     * @param updatedStudent the updated student
     * @return the response entity
     */
    @PutMapping("/{id}")
    public ResponseEntity updateStudent(@PathVariable Integer id, @RequestBody Student updatedStudent) {
        return testService.updateStudent(id, updatedStudent);
    }

    /**
     * Delete student response entity.
     *
     * @param id the id
     * @return the response entity
     */
    @DeleteMapping("/{id}")
    public ResponseEntity deleteStudent(@PathVariable int id) {
        return testService.deleteStudent(id);
    }
}