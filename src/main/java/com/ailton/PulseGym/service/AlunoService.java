package com.ailton.PulseGym.service;

import com.ailton.PulseGym.model.Aluno;
import com.ailton.PulseGym.model.Instrutor;
import com.ailton.PulseGym.model.Plano;
import com.ailton.PulseGym.model.Treino;
import com.ailton.PulseGym.repository.AlunoRepository;
import com.ailton.PulseGym.repository.AlunoTreinoRepository;
import com.ailton.PulseGym.repository.InstrutorRepository;
import com.ailton.PulseGym.repository.PlanoRepository;
import com.ailton.PulseGym.repository.TreinoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final PlanoRepository planoRepository;
    private final TreinoRepository treinoRepository;
    private final InstrutorRepository instrutorRepository;
    private final AlunoTreinoRepository alunoTreinoRepository;

    public AlunoService(AlunoRepository alunoRepository,
                        PlanoRepository planoRepository,
                        TreinoRepository treinoRepository,
                        InstrutorRepository instrutorRepository,
                        AlunoTreinoRepository alunoTreinoRepository) {
        this.alunoRepository = alunoRepository;
        this.planoRepository = planoRepository;
        this.treinoRepository = treinoRepository;
        this.instrutorRepository = instrutorRepository;
        this.alunoTreinoRepository = alunoTreinoRepository;
    }

    public Aluno cadastrarAluno(Aluno aluno, Long planoId) {
        Plano plano = planoRepository.findById(planoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Plano não encontrado: " + planoId));
        aluno.setPlano(plano);
        return alunoRepository.save(aluno);
    }

    public Treino cadastrarTreino(Treino treino, Long instrutorId) {
        Instrutor instrutor = instrutorRepository.findById(instrutorId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Instrutor não encontrado: " + instrutorId));
        treino.setInstrutor(instrutor);
        return treinoRepository.save(treino);
    }

    public List<Aluno> listarAlunosAtivos() {
        return alunoRepository.findByAtivoTrue();
    }

    public List<Map<String, Object>> rankingAlunos() {
        List<Object[]> resultado = alunoTreinoRepository.findRankingAlunos();
        List<Map<String, Object>> ranking = new ArrayList<>();

        for (Object[] row : resultado) {
            Aluno aluno = (Aluno) row[0];
            Long total = (Long) row[1];

            Map<String, Object> entry = new HashMap<>();
            entry.put("alunoId", aluno.getId());
            entry.put("nome", aluno.getNome());
            entry.put("email", aluno.getEmail());
            entry.put("totalTreinosConcluidos", total);
            ranking.add(entry);
        }
        return ranking;
    }
}
