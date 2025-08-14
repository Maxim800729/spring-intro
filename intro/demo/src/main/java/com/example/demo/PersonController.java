package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.PostConstruct;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/people")
public class PersonController {
    private final PersonRepoInMemory repo;

    public PersonController(PersonRepoInMemory repo) {
        this.repo = repo;
    }

    // Добавляем тестовые данные при старте
    @PostConstruct
    public void init() {
        repo.save(new Person(null, "Maxim", "Chakanov", 45));
        repo.save(new Person(null, "Ivab", "Ivanov", 55));
        repo.save(new Person(null, "Farid", "Abdullaev", 29));
    }

    // CREATE
    @PostMapping
    public ResponseEntity<Person> create(@RequestBody Person body) {
        Person saved = repo.save(body);
        return ResponseEntity.created(URI.create("/api/people/" + saved.getId())).body(saved);
    }

    // READ all
    @GetMapping
    public List<Person> all() {
        return repo.findAll();
    }

    // READ one
    @GetMapping("/{id}")
    public ResponseEntity<Person> one(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Person> update(@PathVariable Long id, @RequestBody Person body) {
        return repo.findById(id).map(existing -> {
            existing.setName(body.getName());
            existing.setSurname(body.getSurname());
            existing.setAge(body.getAge());
            repo.save(existing);
            return ResponseEntity.ok(existing);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
