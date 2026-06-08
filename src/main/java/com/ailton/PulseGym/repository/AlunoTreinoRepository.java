package com.ailton.PulseGym.repository;

import com.ailton.PulseGym.model.AlunoTreino;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlunoTreinoRepository extends JpaRepository<AlunoTreino, Long> {

    @Query("SELECT at.aluno, COUNT(at) as totalConcluidos " +
            "FROM AlunoTreino at " +
            "WHERE at.concluido = true " +
            "GROUP BY at.aluno " +
            "ORDER BY totalConcluidos DESC")
    List<Object[]> findRankingAlunos();
}
