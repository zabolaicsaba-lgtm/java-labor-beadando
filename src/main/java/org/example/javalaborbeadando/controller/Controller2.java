package org.example.javalaborbeadando.controller;

import jakarta.validation.Valid;
import org.example.javalaborbeadando.dto.RegisztracioUrlap;
import org.example.javalaborbeadando.entity.User;
import org.example.javalaborbeadando.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class Controller2 {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public Controller2(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("urlap", new RegisztracioUrlap());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("urlap") RegisztracioUrlap urlap, BindingResult errors) {
        if (!errors.hasErrors() && userRepository.findByUsername(urlap.getUsername()).isPresent()) {
            errors.rejectValue("username", "foglalt", "Ez a felhasználónév már foglalt.");
        }
        if (!errors.hasErrors()) {
            try {
                userRepository.saveAndFlush(new User(urlap.getUsername(), passwordEncoder.encode(urlap.getPassword()), "USER"));
                return "redirect:/login?registered";
            } catch (DataIntegrityViolationException ex) {
                if (userRepository.findByUsername(urlap.getUsername()).isEmpty()) {
                    throw ex;
                }
                errors.rejectValue("username", "foglalt", "Ez a felhasználónév már foglalt.");
            }
        }
        urlap.setPassword("");
        return "register";
    }
}
