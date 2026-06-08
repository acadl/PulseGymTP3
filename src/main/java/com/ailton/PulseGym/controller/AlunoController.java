package com.ailton.PulseGym.controller;

import com.ailton.PulseGym.model.Aluno;
import com.ailton.PulseGym.model.Treino;
import com.ailton.PulseGym.service.AlunoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping("/alunos")
    public ResponseEntity<Aluno> cadastrarAluno(@RequestBody Aluno aluno,
                                                @RequestParam Long planoId) {
        Aluno salvo = alunoService.cadastrarAluno(aluno, planoId);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @PostMapping("/treinos")
    public ResponseEntity<Treino> cadastrarTreino(@RequestBody Treino treino,
                                                  @RequestParam Long instrutorId) {
        Treino salvo = alunoService.cadastrarTreino(treino, instrutorId);
        return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
    }

    @GetMapping("/alunos/ativos")
    public ResponseEntity<List<Aluno>> listarAlunosAtivos() {
        return ResponseEntity.ok(alunoService.listarAlunosAtivos());
    }

    @GetMapping("/alunos/ranking")
    public ResponseEntity<List<Map<String, Object>>> rankingAlunos() {
        return ResponseEntity.ok(alunoService.rankingAlunos());
    }
}

