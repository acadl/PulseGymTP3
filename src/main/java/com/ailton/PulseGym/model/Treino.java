package com.ailton.PulseGym.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "treino")
public class Treino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome_treino", nullable = false)
    private String nomeTreino;
    @Column(name = "foco_principal", nullable = false)
    private String focoPrincipal;
    @ManyToOne
    @JoinColumn(name = "instrutor_id")
    private Instrutor instrutor;
    @OneToMany(mappedBy = "treino", cascade = CascadeType.ALL)
    private List<AlunoTreino> alunoTreinos;
    public Treino() {}
    public Treino(String nomeTreino, String focoPrincipal, Instrutor instrutor) {
        this.nomeTreino = nomeTreino;
        this.focoPrincipal = focoPrincipal;
        this.instrutor = instrutor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeTreino() { return nomeTreino; }
    public void setNomeTreino(String nomeTreino) { this.nomeTreino = nomeTreino; }
    public String getFocoPrincipal() { return focoPrincipal; }
    public void setFocoPrincipal(String focoPrincipal) { this.focoPrincipal = focoPrincipal; }
    public Instrutor getInstrutor() { return instrutor; }
    public void setInstrutor(Instrutor instrutor) { this.instrutor = instrutor; }
    public List<AlunoTreino> getAlunoTreinos() { return alunoTreinos; }
    public void setAlunoTreinos(List<AlunoTreino> alunoTreinos) { this.alunoTreinos = alunoTreinos; }
}
