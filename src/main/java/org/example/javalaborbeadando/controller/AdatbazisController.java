package org.example.javalaborbeadando.controller;

import org.example.javalaborbeadando.repository.ToronyRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdatbazisController {

    private final ToronyRepository toronyRepository;

    public AdatbazisController(ToronyRepository toronyRepository) {
        this.toronyRepository = toronyRepository;
    }

    @GetMapping("/adatbazis")
    public String adatbazis(Model model) {
        model.addAttribute("tornyok", toronyRepository.findAllByOrderByIdAsc());

        return "adatbazis";
    }
}
