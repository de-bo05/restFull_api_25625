package com.example.student.controller;

import com.example.student.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final List<Student> students = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public StudentController() {
        students.add(new Student(idCounter.getAndIncrement(), "Alice Johnson", 20, "Computer Science"));
        students.add(new Student(idCounter.getAndIncrement(), "Bob Smith", 22, "Mathematics"));
    }

    @GetMapping
    public ResponseEntity<List<Student>> list(@RequestParam(required = false) String name,
                                              @RequestParam(required = false) String major) {
        List<Student> result = students;
        if (name != null) result = result.stream().filter(s -> s.getName().toLowerCase().contains(name.toLowerCase())).collect(Collectors.toList());
        if (major != null) result = result.stream().filter(s -> s.getMajor().toLowerCase().contains(major.toLowerCase())).collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> get(@PathVariable Long id) {
        Optional<Student> opt = students.stream().filter(s -> s.getId().equals(id)).findFirst();
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student s) {
        s.setId(idCounter.getAndIncrement());
        students.add(s);
        return ResponseEntity.status(HttpStatus.CREATED).body(s);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student s) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                s.setId(id);
                students.set(i, s);
                return ResponseEntity.ok(s);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Student> patchMajor(@PathVariable Long id, @RequestParam String major) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                s.setMajor(major);
                return ResponseEntity.ok(s);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = students.removeIf(s -> s.getId().equals(id));
        if (removed) return ResponseEntity.noContent().build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
