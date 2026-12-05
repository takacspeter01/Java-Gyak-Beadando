package org.example.java_gyak_spring_beadando.controller;

import org.example.java_gyak_spring_beadando.entity.Gep;
import org.example.java_gyak_spring_beadando.repository.GepRepository;
import org.example.java_gyak_spring_beadando.repository.ProcesszorRepository;
import org.example.java_gyak_spring_beadando.repository.OprendszerRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/crud")
public class GepCrudController {

    private final GepRepository gepRepository;
    private final ProcesszorRepository processzorRepository;
    private final OprendszerRepository oprendszerRepository;

    public GepCrudController(
            GepRepository gepRepository,
            ProcesszorRepository processzorRepository,
            OprendszerRepository oprendszerRepository) {

        this.gepRepository = gepRepository;
        this.processzorRepository = processzorRepository;
        this.oprendszerRepository = oprendszerRepository;
    }

    @GetMapping
    public String listazas(Model model) {
        model.addAttribute("gepek", gepRepository.findAll());
        return "crud";
    }

    @GetMapping("/new")
    public String ujGep(Model model) {
        model.addAttribute("gep", new Gep());
        model.addAttribute("processzorok",
                processzorRepository.findAll());
        model.addAttribute("oprendszerek",
                oprendszerRepository.findAll());

        return "crud-form";
    }

    @GetMapping("/edit/{id}")
    public String szerkesztes(
            @PathVariable Long id, Model model) {

        Gep gep = gepRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND));

        model.addAttribute("gep", gep);
        model.addAttribute("processzorok",
                processzorRepository.findAll());
        model.addAttribute("oprendszerek",
                oprendszerRepository.findAll());

        return "crud-form";
    }

    @PostMapping("/save")
    public String mentes(@ModelAttribute Gep gep) {

        if (gep.getId() != null
                && !gepRepository.existsById(gep.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND);
        }

        gepRepository.save(gep);

        return "redirect:/crud";
    }

    @PostMapping("/delete/{id}")
    public String torles(@PathVariable Long id) {

        gepRepository.deleteById(id);

        return "redirect:/crud";
    }
}