package com.ailton.PulseGym.controller;

import com.ailton.PulseGym.model.mongo.AvaliacaoFisica;
import com.ailton.PulseGym.service.AvaliacaoFisicaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/avaliacoes")
public class AvaliacaoFisicaController {

    private final AvaliacaoFisicaService service;

    public AvaliacaoFisicaController(AvaliacaoFisicaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AvaliacaoFisica> cadastrar(@RequestBody AvaliacaoFisica avaliacao) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrar(avaliacao));
    }

    @GetMapping("/aluno/{alunoId}")
    public ResponseEntity<List<AvaliacaoFisica>> listarPorAluno(@PathVariable Long alunoId) {
        return ResponseEntity.ok(service.listarPorAluno(alunoId));
    }
}
