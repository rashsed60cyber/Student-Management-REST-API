package com.example.studentapi;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListMap;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    // Keep student records ordered by ID. Changes last until the server stops.
    private final ConcurrentSkipListMap<Long, Student> students = new ConcurrentSkipListMap<>();

    @PostMapping
    public ResponseEntity<Student> add(@Valid @RequestBody Student student) {
        if (students.putIfAbsent(student.id(), student) != null) {
            return ResponseEntity.status(409).build();
        }
        return ResponseEntity.created(URI.create("/api/students/" + student.id())).body(student);
    }

    @GetMapping
    public List<Student> findAll() {
        return List.copyOf(students.values());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> find(@PathVariable long id) {
        return ResponseEntity.ofNullable(students.get(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable long id, @Valid @RequestBody Student student) {
        if (id != student.id()) {
            return ResponseEntity.badRequest().build();
        }
        if (students.replace(id, student) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        if (students.remove(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
