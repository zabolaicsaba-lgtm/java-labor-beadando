package org.example.javalaborbeadando.controller;

import jakarta.validation.Valid;
import org.example.javalaborbeadando.dto.ToronyAdatok;
import org.example.javalaborbeadando.dto.ToronyValasz;
import org.example.javalaborbeadando.repository.ToronyRepository;
import org.example.javalaborbeadando.service.ToronySzolgaltatas;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/tornyok")
public class ToronyApiController {
    private final ToronyRepository repository;
    private final ToronySzolgaltatas szolgaltatas;

    public ToronyApiController(ToronyRepository repository, ToronySzolgaltatas szolgaltatas) {
        this.repository = repository;
        this.szolgaltatas = szolgaltatas;
    }

    @GetMapping
    public List<ToronyValasz> listazas() {
        return repository.findAllByOrderByIdAsc().stream().map(ToronyValasz::from).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ToronyValasz> egyTorony(@PathVariable Integer id) {
        return ResponseEntity.of(repository.findWithHelyszinById(id).map(ToronyValasz::from));
    }

    @PostMapping
    public ResponseEntity<ToronyValasz> letrehozas(@Valid @RequestBody ToronyAdatok adatok) {
        try {
            Integer id = szolgaltatas.letrehozas(adatok);
            ToronyValasz valasz = repository.findWithHelyszinById(id).map(ToronyValasz::from)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR));
            return ResponseEntity.created(ServletUriComponentsBuilder.fromCurrentRequest()
                    .path("/{id}").buildAndExpand(id).toUri()).body(valasz);
        } catch (NoSuchElementException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ToronyValasz> modositas(@PathVariable Integer id,
                                                  @Valid @RequestBody ToronyAdatok adatok) {
        try {
            szolgaltatas.modositas(id, adatok);
            return egyTorony(id);
        } catch (NoSuchElementException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> torles(@PathVariable Integer id) {
        try {
            szolgaltatas.torles(id);
            return ResponseEntity.noContent().build();
        } catch (NoSuchElementException ex) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage(), ex);
        }
    }
}
