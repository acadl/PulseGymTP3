package com.ailton.PulseGym.service;

import com.ailton.PulseGym.model.mongo.AvaliacaoFisica;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class AvaliacaoFisicaService {

    private final List<AvaliacaoFisica> store = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    public AvaliacaoFisica cadastrar(AvaliacaoFisica avaliacao) {
        avaliacao.setId(String.valueOf(idCounter.getAndIncrement()));
        store.add(avaliacao);
        return avaliacao;
    }

    public List<AvaliacaoFisica> listarPorAluno(Long alunoId) {
        return store.stream()
                .filter(a -> alunoId.equals(a.getAlunoId()))
                .collect(Collectors.toList());
    }
}
