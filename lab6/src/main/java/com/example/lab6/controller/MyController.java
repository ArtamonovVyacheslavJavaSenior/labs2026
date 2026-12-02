package com.example.lab6.controller;

import com.example.lab6.entity.Student;
import com.example.lab6.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api")
public class MyController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public List<Student> allStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Object> getStudent(@PathVariable("id") int id) {
        Student student = studentService.getStudent(id);
        if (student == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "error", "Студент с id " + id + " не найден"));
        }
        return ResponseEntity.ok(student);
    }

    @PostMapping("/students")
    public ResponseEntity<Object> saveStudent(@RequestBody Student student) {
        try {
            Student saved = studentService.saveStudent(student);
            log.info("Сохранен студент: {}", saved);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            log.error("Ошибка сохранения студента: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "error", e.getMessage()));
        }
    }

    @PutMapping("/students")
    public ResponseEntity<Object> updateStudent(@RequestBody Student student) {
        if (student.getId() == 0 || studentService.getStudent(student.getId()) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "error", "Студент с id " + student.getId() + " не найден"));
        }
        try {
            Student updated = studentService.saveStudent(student);
            log.info("Изменен студент: {}", updated);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            log.error("Ошибка изменения студента: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "error", e.getMessage()));
        }
    }

    @DeleteMapping("/students/{id}")
    public ResponseEntity<Object> deleteStudent(@PathVariable("id") int id) {
        if (studentService.getStudent(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "error", "Студент с id " + id + " не найден"));
        }
        studentService.deleteStudent(id);
        log.info("Удален студент с id {}", id);
        return ResponseEntity.ok(Map.of("success", true, "message", "Студент успешно удален"));
    }
}
