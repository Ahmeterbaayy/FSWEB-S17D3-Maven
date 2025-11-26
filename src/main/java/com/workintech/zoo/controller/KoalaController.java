package com.workintech.zoo.controller;

import com.workintech.zoo.entity.Koala;
import com.workintech.zoo.exceptions.ZooException;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/koalas")
public class KoalaController {

    private Map<Long, Koala> koalas;

    @PostConstruct
    public void loadAll() {
        log.info("PostConstruct worked!");
        this.koalas = new HashMap<>();
    }

    @GetMapping
    public List<Koala> findAll() {
        log.info("Find all koalas triggered");
        return this.koalas.values().stream().toList();
    }

    @GetMapping("/{id}")
    public Koala find(@PathVariable("id") long id) {
        log.info("Find koala by id triggered: " + id);
        if (id <= 0) {
            throw new ZooException("Id cannot be zero or less than zero!", HttpStatus.BAD_REQUEST);
        }
        Koala foundKoala = this.koalas.get(id);
        if (foundKoala == null) {
            throw new ZooException("Koala not found with id: " + id, HttpStatus.NOT_FOUND);
        }
        return foundKoala;
    }

    @PostMapping
    public Koala save(@RequestBody Koala koala) {
        log.info("Save koala triggered");
        if (koala.getId() == null || koala.getId() <= 0) {
            throw new ZooException("Koala id is not valid!", HttpStatus.BAD_REQUEST);
        }
        if (koala.getName() == null || koala.getName().trim().isEmpty()) {
            throw new ZooException("Koala name cannot be null or empty!", HttpStatus.BAD_REQUEST);
        }
        if (koala.getWeight() == null || koala.getWeight() <= 0) {
            throw new ZooException("Koala weight cannot be null or negative!", HttpStatus.BAD_REQUEST);
        }
        if (koala.getSleepHour() == null || koala.getSleepHour() < 0 || koala.getSleepHour() > 24) {
            throw new ZooException("Koala sleep hour must be between 0 and 24!", HttpStatus.BAD_REQUEST);
        }
        this.koalas.put(koala.getId(), koala);
        return koala;
    }

    @PutMapping("/{id}")
    public Koala update(@PathVariable("id") long id, @RequestBody Koala koala) {
        log.info("Update koala triggered: " + id);
        if (id <= 0) {
            throw new ZooException("Id cannot be zero or less than zero!", HttpStatus.BAD_REQUEST);
        }
        koala.setId(id);

        if (koala.getName() == null || koala.getName().trim().isEmpty()) {
            throw new ZooException("Koala name cannot be null or empty!", HttpStatus.BAD_REQUEST);
        }
        if (koala.getWeight() == null || koala.getWeight() <= 0) {
            throw new ZooException("Koala weight cannot be null or negative!", HttpStatus.BAD_REQUEST);
        }
        if (koala.getSleepHour() == null || koala.getSleepHour() < 0 || koala.getSleepHour() > 24) {
            throw new ZooException("Koala sleep hour must be between 0 and 24!", HttpStatus.BAD_REQUEST);
        }

        if (!this.koalas.containsKey(id)) {
            throw new ZooException("Koala not found with id: " + id, HttpStatus.NOT_FOUND);
        }

        this.koalas.put(id, koala);
        return koala;
    }

    @DeleteMapping("/{id}")
    public Koala delete(@PathVariable("id") long id) {
        log.info("Delete koala triggered: " + id);
        if (id <= 0) {
            throw new ZooException("Id cannot be zero or less than zero!", HttpStatus.BAD_REQUEST);
        }
        Koala removedKoala = this.koalas.get(id);
        if (removedKoala == null) {
            throw new ZooException("Koala not found with id: " + id, HttpStatus.NOT_FOUND);
        }
        this.koalas.remove(id);
        return removedKoala;
    }
}
