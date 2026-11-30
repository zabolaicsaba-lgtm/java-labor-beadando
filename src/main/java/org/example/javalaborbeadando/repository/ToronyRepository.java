package org.example.javalaborbeadando.repository;

import org.example.javalaborbeadando.entity.Torony;
import org.example.javalaborbeadando.dto.MegyeiToronyszam;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ToronyRepository extends JpaRepository<Torony, Integer> {

    @EntityGraph(attributePaths = {"helyszin", "helyszin.megye"})
    List<Torony> findAllByOrderByIdAsc();

    @EntityGraph(attributePaths = {"helyszin", "helyszin.megye"})
    Optional<Torony> findWithHelyszinById(Integer id);

    @Query("""
            select new org.example.javalaborbeadando.dto.MegyeiToronyszam(
                m.nev, sum(t.darab))
            from Torony t
            join t.helyszin h
            join h.megye m
            group by m.id, m.nev
            order by m.nev, m.id
            """)
    List<MegyeiToronyszam> osszesitesMegyenkent();
}
