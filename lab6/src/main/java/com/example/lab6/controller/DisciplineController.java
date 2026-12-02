package com.example.lab6.controller;

import com.example.lab6.entity.Discipline;
import com.example.lab6.service.DisciplineService;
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

/**
 * Контроллер для работы с учебными дисциплинами.
 */
@Slf4j
@RestController
@RequestMapping("/api")
public class DisciplineController {

    @Autowired
    private DisciplineService disciplineService;

    @GetMapping("/disciplines")
    public List<Discipline> allDisciplines() {
        return disciplineService.getAllDisciplines();
    }

    @GetMapping("/disciplines/{id}")
    public ResponseEntity<Object> getDiscipline(@PathVariable("id") int id) {
        Discipline discipline = disciplineService.getDiscipline(id);
        if (discipline == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "error", "Дисциплина с id " + id + " не найдена"));
        }
        return ResponseEntity.ok(discipline);
    }

    @PostMapping("/disciplines")
    public ResponseEntity<Object> saveDiscipline(@RequestBody Discipline discipline) {
        try {
            Discipline saved = disciplineService.saveDiscipline(discipline);
            log.info("Сохранена дисциплина: {}", saved);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception e) {
            log.error("Ошибка сохранения дисциплины: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "error", e.getMessage()));
        }
    }

    @PutMapping("/disciplines")
    public ResponseEntity<Object> updateDiscipline(@RequestBody Discipline discipline) {
        if (discipline.getId() == 0 || disciplineService.getDiscipline(discipline.getId()) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "error", "Дисциплина с id " + discipline.getId() + " не найдена"));
        }
        try {
            Discipline updated = disciplineService.saveDiscipline(discipline);
            log.info("Изменена дисциплина: {}", updated);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            log.error("Ошибка изменения дисциплины: {}", e.getMessage(), e);
            return ResponseEntity.badRequest()
                    .body(Map.of("success", false, "error", e.getMessage()));
        }
    }

    @DeleteMapping("/disciplines/{id}")
    public ResponseEntity<Object> deleteDiscipline(@PathVariable("id") int id) {
        if (disciplineService.getDiscipline(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("success", false, "error", "Дисциплина с id " + id + " не найдена"));
        }
        disciplineService.deleteDiscipline(id);
        log.info("Удалена дисциплина с id {}", id);
        return ResponseEntity.ok(Map.of("success", true, "message", "Дисциплина успешно удалена"));
    }
}
