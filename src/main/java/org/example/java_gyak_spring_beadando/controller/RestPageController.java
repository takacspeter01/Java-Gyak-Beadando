package org.example.java_gyak_spring_beadando.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RestPageController {

    @GetMapping("/rest")
    public String restPage() {
        return "rest";
    }
}