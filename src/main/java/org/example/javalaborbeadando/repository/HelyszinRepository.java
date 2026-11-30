package org.example.javalaborbeadando.repository;

import org.example.javalaborbeadando.entity.Helyszin;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HelyszinRepository extends JpaRepository<Helyszin, Integer> {
    List<Helyszin> findAllByOrderByNevAscIdAsc();
}
