package org.example.java_gyak_spring_beadando.controller;

import org.example.java_gyak_spring_beadando.repository.GepRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DiagramController {

    private final GepRepository gepRepository;

    public DiagramController(GepRepository gepRepository) {
        this.gepRepository = gepRepository;
    }

    @GetMapping("/diagram")
    public String diagramPage(Model model) {

        List<Object[]> adatok =
                gepRepository.getGyartonkentiDarabszam();

        List<String> gyartok = new ArrayList<>();
        List<Long> darabszamok = new ArrayList<>();

        for (Object[] sor : adatok) {
            gyartok.add((String) sor[0]);
            darabszamok.add(
                    sor[1] == null ? 0L : ((Number) sor[1]).longValue()
            );
        }

        model.addAttribute("gyartok", gyartok);
        model.addAttribute("darabszamok", darabszamok);

        return "diagram";
    }
}
