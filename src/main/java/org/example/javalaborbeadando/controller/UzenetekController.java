package org.example.javalaborbeadando.controller;

import org.example.javalaborbeadando.repository.UzenetRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UzenetekController {
    private final UzenetRepository repository;

    public UzenetekController(UzenetRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/uzenetek")
    public String uzenetek(Model model) {

        model.addAttribute("uzenetek", repository.findAllByOrderByKuldesIdejeDescIdDesc());
        return "uzenetek";
    }
}
