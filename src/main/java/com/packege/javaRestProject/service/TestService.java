package com.packege.javaRestProject.service;

import com.packege.javaRestProject.entity.Student;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * The interface Test service.
 */
public interface TestService {

    /**
     * Add student response entity.
     *
     * @param student the student
     * @return the response entity
     */
    ResponseEntity addStudent(Student student);

    /**
     * Gets students.
     *
     * @return the students
     */
    ResponseEntity<List<Student>> getStudents();

    /**
     * Gets student.
     *
     * @param id the id
     * @return the student
     */
    ResponseEntity<Student> getStudent(Integer id);

    /**
     * Update student response entity.
     *
     * @param id      the id
     * @param student the student
     * @return the response entity
     */
    ResponseEntity updateStudent(Integer id, Student student);

    /**
     * Delete student response entity.
     *
     * @param id the id
     * @return the response entity
     */
    ResponseEntity deleteStudent(Integer id);
}