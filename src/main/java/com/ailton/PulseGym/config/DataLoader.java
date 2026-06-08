package com.ailton.PulseGym.config;

import com.ailton.PulseGym.model.Instrutor;
import com.ailton.PulseGym.model.Plano;
import com.ailton.PulseGym.repository.InstrutorRepository;
import com.ailton.PulseGym.repository.PlanoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    private final PlanoRepository planoRepository;
    private final InstrutorRepository instrutorRepository;

    public DataLoader(PlanoRepository planoRepository, InstrutorRepository instrutorRepository) {
        this.planoRepository = planoRepository;
        this.instrutorRepository = instrutorRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (planoRepository.count() == 0) {
            planoRepository.save(new Plano("Básico",    new BigDecimal("89.90")));
            planoRepository.save(new Plano("Medium",   new BigDecimal("140.00")));
            planoRepository.save(new Plano("Diamante",     new BigDecimal("329.90")));
        }
        if (instrutorRepository.count() == 0) {
            instrutorRepository.save(new Instrutor("Rayane França",  "CREF-000001-G/RN"));
            instrutorRepository.save(new Instrutor("Dyego Costa", "CREF-000002-G/RN"));
        }
    }
}