package com.workintech.zoo.controller;

import com.workintech.zoo.entity.Kangaroo;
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
@RequestMapping("/kangaroos")
public class KangarooController {

    private Map<Long, Kangaroo> kangaroos;

    @PostConstruct
    public void loadAll() {
        log.info("PostConstruct worked!");
        this.kangaroos = new HashMap<>();
    }

    @GetMapping
    public List<Kangaroo> findAll() {
        log.info("Find all kangaroos triggered");
        return this.kangaroos.values().stream().toList();
    }

    @GetMapping("/{id}")
    public Kangaroo find(@PathVariable("id") long id) {
        log.info("Find kangaroo by id triggered: " + id);
        if (id <= 0) {
            throw new ZooException("Id cannot be zero or less than zero!", HttpStatus.BAD_REQUEST);
        }
        Kangaroo foundKangaroo = this.kangaroos.get(id);
        if (foundKangaroo == null) {
            throw new ZooException("Kangaroo not found with id: " + id, HttpStatus.NOT_FOUND);
        }
        return foundKangaroo;
    }

    @PostMapping
    public Kangaroo save(@RequestBody Kangaroo kangaroo) {
        log.info("Save kangaroo triggered");
        if (kangaroo.getId() == null || kangaroo.getId() <= 0) {
            throw new ZooException("Kangaroo id is not valid!", HttpStatus.BAD_REQUEST);
        }
        if (kangaroo.getName() == null || kangaroo.getName().trim().isEmpty()) {
            throw new ZooException("Kangaroo name cannot be null or empty!", HttpStatus.BAD_REQUEST);
        }
        if (kangaroo.getWeight() == null || kangaroo.getWeight() <= 0) {
            throw new ZooException("Kangaroo weight cannot be null or negative!", HttpStatus.BAD_REQUEST);
        }
        this.kangaroos.put(kangaroo.getId(), kangaroo);
        return kangaroo;
    }

    @PutMapping("/{id}")
    public Kangaroo update(@PathVariable("id") long id, @RequestBody Kangaroo kangaroo) {
        log.info("Update kangaroo triggered: " + id);
        if (id <= 0) {
            throw new ZooException("Id cannot be zero or less than zero!", HttpStatus.BAD_REQUEST);
        }
        kangaroo.setId(id);

        if (kangaroo.getName() == null || kangaroo.getName().trim().isEmpty()) {
            throw new ZooException("Kangaroo name cannot be null or empty!", HttpStatus.BAD_REQUEST);
        }
        if (kangaroo.getWeight() == null || kangaroo.getWeight() <= 0) {
            throw new ZooException("Kangaroo weight cannot be null or negative!", HttpStatus.BAD_REQUEST);
        }

        if (!this.kangaroos.containsKey(id)) {
            throw new ZooException("Kangaroo not found with id: " + id, HttpStatus.NOT_FOUND);
        }

        this.kangaroos.put(id, kangaroo);
        return kangaroo;
    }

    @DeleteMapping("/{id}")
    public Kangaroo delete(@PathVariable("id") long id) {
        log.info("Delete kangaroo triggered: " + id);
        if (id <= 0) {
            throw new ZooException("Id cannot be zero or less than zero!", HttpStatus.BAD_REQUEST);
        }
        Kangaroo removedKangaroo = this.kangaroos.get(id);
        if (removedKangaroo == null) {
            throw new ZooException("Kangaroo not found with id: " + id, HttpStatus.NOT_FOUND);
        }
        this.kangaroos.remove(id);
        return removedKangaroo;
    }
}
