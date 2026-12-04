package org.example.java_gyak_spring_beadando.controller;

import jakarta.validation.Valid;
import org.example.java_gyak_spring_beadando.entity.KapcsolatUzenet;
import org.example.java_gyak_spring_beadando.repository.KapcsolatUzenetRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/contact")
public class KapcsolatController {

    private final KapcsolatUzenetRepository kapcsolatUzenetRepository;

    public KapcsolatController(KapcsolatUzenetRepository kapcsolatUzenetRepository) {
        this.kapcsolatUzenetRepository = kapcsolatUzenetRepository;
    }

    @GetMapping
    public String showContactForm(Model model) {
        if (!model.containsAttribute("kapcsolatUzenet")) {
            model.addAttribute("kapcsolatUzenet", new KapcsolatUzenet());
        }
        return "contact";
    }

    @PostMapping
    public String submitContactForm(
            @Valid @ModelAttribute("kapcsolatUzenet") KapcsolatUzenet uzenet,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "contact";
        }

        kapcsolatUzenetRepository.save(uzenet);
        redirectAttributes.addFlashAttribute("successMessage", "Köszönjük! Az üzenetedet sikeresen mentettük.");
        return "redirect:/contact";
    }
}