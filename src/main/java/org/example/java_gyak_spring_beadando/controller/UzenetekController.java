package org.example.java_gyak_spring_beadando.controller;

import org.example.java_gyak_spring_beadando.repository.KapcsolatUzenetRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/messages")
public class UzenetekController {

    private final KapcsolatUzenetRepository kapcsolatUzenetRepository;

    public UzenetekController(KapcsolatUzenetRepository kapcsolatUzenetRepository) {
        this.kapcsolatUzenetRepository = kapcsolatUzenetRepository;
    }

    @GetMapping
    public String listMessages(Model model) {
        model.addAttribute("uzenetek", kapcsolatUzenetRepository.findAllByOrderByKuldveEkkorDescIdDesc());
        return "messages";
    }
}
