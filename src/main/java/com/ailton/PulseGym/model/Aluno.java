package com.ailton.PulseGym.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "aluno")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nome;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(name = "data_nascimento")
    private LocalDate dataNascimento;
    @Column(nullable = false)
    private Boolean ativo = true;
    @ManyToOne
    @JoinColumn(name = "plano_id")
    private Plano plano;
    @OneToMany(mappedBy = "aluno", cascade = CascadeType.ALL)
    private List<AlunoTreino> alunoTreinos;
    // Construtores
    public Aluno() {}
    public Aluno(String nome, String email, LocalDate dataNascimento, Boolean ativo, Plano plano) {
        this.nome = nome;
        this.email = email;
        this.dataNascimento = dataNascimento;
        this.ativo = ativo;
        this.plano = plano;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }
    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }
    public Plano getPlano() { return plano; }
    public void setPlano(Plano plano) { this.plano = plano; }
    public List<AlunoTreino> getAlunoTreinos() { return alunoTreinos; }
    public void setAlunoTreinos(List<AlunoTreino> alunoTreinos) { this.alunoTreinos = alunoTreinos; }
}
