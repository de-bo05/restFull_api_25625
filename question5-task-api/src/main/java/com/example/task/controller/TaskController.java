package com.example.task.controller;

import com.example.task.model.Task;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public TaskController() {
        tasks.add(new Task(idCounter.getAndIncrement(), "Buy groceries", "Milk, eggs, bread", false, "2026-02-10"));
        tasks.add(new Task(idCounter.getAndIncrement(), "Pay bills", "Electricity bill", true, "2026-02-05"));
    }

    @GetMapping
    public ResponseEntity<List<Task>> list(@RequestParam(required = false) Boolean completed,
                                           @RequestParam(required = false) String title) {
        List<Task> result = tasks;
        if (completed != null) result = result.stream().filter(t -> t.isCompleted() == completed).collect(Collectors.toList());
        if (title != null) result = result.stream().filter(t -> t.getTitle().toLowerCase().contains(title.toLowerCase())).collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> get(@PathVariable Long id) {
        Optional<Task> opt = tasks.stream().filter(t -> t.getId().equals(id)).findFirst();
        return opt.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    @PostMapping
    public ResponseEntity<Task> create(@RequestBody Task t) {
        t.setId(idCounter.getAndIncrement());
        tasks.add(t);
        return ResponseEntity.status(HttpStatus.CREATED).body(t);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> replace(@PathVariable Long id, @RequestBody Task t) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(id)) {
                t.setId(id);
                tasks.set(i, t);
                return ResponseEntity.ok(t);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Task> markComplete(@PathVariable Long id) {
        for (Task t : tasks) {
            if (t.getId().equals(id)) {
                t.setCompleted(true);
                return ResponseEntity.ok(t);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean removed = tasks.removeIf(t -> t.getId().equals(id));
        if (removed) return ResponseEntity.noContent().build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
