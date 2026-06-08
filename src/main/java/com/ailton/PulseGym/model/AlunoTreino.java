package com.ailton.PulseGym.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "aluno_treino")
public class AlunoTreino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "aluno_id", nullable = false)
    private Aluno aluno;
    @ManyToOne
    @JoinColumn(name = "treino_id", nullable = false)
    private Treino treino;

    @Column(name = "data_inicio", nullable = false)
    private LocalDate dataInicio;
    @Column(name = "concluido", nullable = false)
    private Boolean concluido = false;
    public AlunoTreino() {}
    public AlunoTreino(Aluno aluno, Treino treino, LocalDate dataInicio, Boolean concluido) {
        this.aluno = aluno;
        this.treino = treino;
        this.dataInicio = dataInicio;
        this.concluido = concluido;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) { this.aluno = aluno; }
    public Treino getTreino() { return treino; }
    public void setTreino(Treino treino) { this.treino = treino; }
    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }
    public Boolean getConcluido() { return concluido; }
    public void setConcluido(Boolean concluido) { this.concluido = concluido; }
}