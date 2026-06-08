package com.ailton.PulseGym.repository;

import com.ailton.PulseGym.model.Instrutor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * EXERCÍCIO 6 — Repositório JPA: Instrutor
 */
@Repository
public interface InstrutorRepository extends JpaRepository<Instrutor, Long> {
}
