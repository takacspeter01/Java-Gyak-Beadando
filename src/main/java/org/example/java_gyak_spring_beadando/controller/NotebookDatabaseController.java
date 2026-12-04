package org.example.java_gyak_spring_beadando.controller;

import org.example.java_gyak_spring_beadando.repository.GepRepository;
import org.example.java_gyak_spring_beadando.repository.OprendszerRepository;
import org.example.java_gyak_spring_beadando.repository.ProcesszorRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NotebookDatabaseController {

    private final GepRepository gepRepository;
    private final ProcesszorRepository processzorRepository;
    private final OprendszerRepository oprendszerRepository;

    public NotebookDatabaseController(
            GepRepository gepRepository,
            ProcesszorRepository processzorRepository,
            OprendszerRepository oprendszerRepository) {
        this.gepRepository = gepRepository;
        this.processzorRepository = processzorRepository;
        this.oprendszerRepository = oprendszerRepository;
    }

    @GetMapping("/database")
    public String databasePage(Model model) {
        model.addAttribute("gepek", gepRepository.findAll());
        model.addAttribute("processzorok", processzorRepository.findAll());
        model.addAttribute("oprendszerek", oprendszerRepository.findAll());
        return "database";
    }
}
