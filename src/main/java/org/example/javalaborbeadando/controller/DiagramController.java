package org.example.javalaborbeadando.controller;

import org.example.javalaborbeadando.repository.ToronyRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DiagramController {

    private final ToronyRepository repository;

    public DiagramController(ToronyRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/diagram")
    public String diagram(Model model) {

        model.addAttribute("osszesites", repository.osszesitesMegyenkent());
        return "diagram";
    }
}
