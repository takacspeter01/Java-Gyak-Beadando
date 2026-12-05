package org.example.java_gyak_spring_beadando.controller;

import org.example.java_gyak_spring_beadando.entity.Gep;
import org.example.java_gyak_spring_beadando.repository.GepRepository;
import org.example.java_gyak_spring_beadando.repository.ProcesszorRepository;
import org.example.java_gyak_spring_beadando.repository.OprendszerRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/gepek")
public class GepRestController {

    private final GepRepository gepRepository;
    private final ProcesszorRepository processzorRepository;
    private final OprendszerRepository oprendszerRepository;

    public GepRestController(
            GepRepository gepRepository,
            ProcesszorRepository processzorRepository,
            OprendszerRepository oprendszerRepository) {

        this.gepRepository = gepRepository;
        this.processzorRepository = processzorRepository;
        this.oprendszerRepository = oprendszerRepository;
    }

    @GetMapping
    public List<Gep> getAll() {
        return gepRepository.findAll();
    }

    @GetMapping("/{id}")
    public Gep getById(@PathVariable Long id) {
        return gepRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "A notebook nem található"));
    }

    @PostMapping
    public ResponseEntity<Gep> create(
            @RequestBody Gep gep) {

        gep.setId(null);
        ellenorzes(gep);

        Gep saved = gepRepository.save(gep);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(saved);
    }

    @PutMapping("/{id}")
    public Gep update(@PathVariable Long id,
                      @RequestBody Gep gep) {

        getById(id);

        gep.setId(id);
        ellenorzes(gep);

        return gepRepository.save(gep);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        getById(id);
        gepRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }

    private void ellenorzes(Gep gep) {

        if (gep.getGyarto() == null
                || gep.getGyarto().isBlank()
                || gep.getTipus() == null
                || gep.getTipus().isBlank()
                || gep.getKijelzo() == null
                || gep.getKijelzo() <= 0
                || gep.getMemoria() == null
                || gep.getMemoria() <= 0
                || gep.getMerevlemez() == null
                || gep.getMerevlemez() <= 0
                || gep.getVideovezerlo() == null
                || gep.getVideovezerlo().isBlank()
                || gep.getAr() == null
                || gep.getAr() < 0
                || gep.getDb() == null
                || gep.getDb() < 0) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Érvénytelen notebook adatok");
        }

        if (gep.getProcesszor() == null
                || gep.getProcesszor().getId() == null
                || gep.getOprendszer() == null
                || gep.getOprendszer().getId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Hiányzó processzor vagy operációs rendszer");
        }

        gep.setProcesszor(
                processzorRepository
                        .findById(gep.getProcesszor().getId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "Érvénytelen processzor"))
        );

        gep.setOprendszer(
                oprendszerRepository
                        .findById(gep.getOprendszer().getId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.BAD_REQUEST,
                                        "Érvénytelen operációs rendszer"))
        );
    }
}