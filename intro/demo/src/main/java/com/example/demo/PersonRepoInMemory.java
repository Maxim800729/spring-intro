package com.example.demo;

import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PersonRepoInMemory {
    private final Map<Long, Person> storage = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    public List<Person> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Person> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Person save(Person p) {
        if (p.getId() == null) {
            p.setId(seq.incrementAndGet());
        }
        storage.put(p.getId(), p);
        return p;
    }

    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }

    public void deleteById(Long id) {
        storage.remove(id);
    }
}
