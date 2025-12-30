package com.packege.javaRestProject.service.serviceImpl;

import com.packege.javaRestProject.entity.Student;
import com.packege.javaRestProject.service.TestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class TestServiceImpl implements TestService {

    private List<Student> students = new ArrayList<>(Arrays.asList(new Student(1, "Alice", 20), new Student(2, "Bob", 22)));

    @Override
    public ResponseEntity addStudent(Student student) {
        students.add(student);
        return new ResponseEntity("Student added successfully.", HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<Student>> getStudents() {
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Student> getStudent(Integer id) {
        return students.stream().filter(s -> s.getId() == id).findFirst().map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    public ResponseEntity updateStudent(Integer id, Student updatedStudent) {
        if (students.stream().anyMatch(s1 -> s1.getId() == id)) {
            for (Student s : students) {
                if (s.getId() == id) {
                    s.setName(updatedStudent.getName());
                    s.setAge(updatedStudent.getAge());
                    return new ResponseEntity<>("Student data updated Succesfully", HttpStatus.OK);
                }
            }
            return null;
        } else {
            return new ResponseEntity("No student found to update.", HttpStatus.BAD_REQUEST);
        }
    }

    @Override
    public ResponseEntity deleteStudent(Integer id) {
        if (students.stream().anyMatch(s1 -> s1.getId() == id)) {
            students.removeIf(s -> s.getId() == id);
            return new ResponseEntity("Student with id " + id + " deleted!", HttpStatus.OK);
        } else {
            return new ResponseEntity("No student data found.", HttpStatus.BAD_REQUEST);
        }
    }
}