package com.ailton.PulseGym.controller;

import com.ailton.PulseGym.service.AcessoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/acesso")
public class AcessoController {

    private final AcessoService acessoService;

    public AcessoController(AcessoService acessoService) {
        this.acessoService = acessoService;
    }

    @PostMapping("/token/{alunoId}")
    public ResponseEntity<Map<String, Object>> gerarToken(@PathVariable Long alunoId) {
        String token = acessoService.gerarToken(alunoId);
        return ResponseEntity.ok(Map.of(
                "alunoId", alunoId,
                "token", token,
                "validoPor", "5 minutos"
        ));
    }

    @GetMapping("/validar/{alunoId}")
    public ResponseEntity<Map<String, Object>> validarToken(@PathVariable Long alunoId,
                                                            @RequestParam String token) {
        boolean valido = acessoService.validarToken(alunoId, token);
        return ResponseEntity.ok(Map.of(
                "valido", valido,
                "mensagem", valido ? "Acesso liberado!" : "Token inválido ou expirado."
        ));
    }
}
