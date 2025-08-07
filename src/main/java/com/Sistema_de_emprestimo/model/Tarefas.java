package com.Sistema_de_emprestimo.model;

import com.Sistema_de_emprestimo.EstadoTarefa;
import jakarta.persistence.*;

@Entity
public class Tarefas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private EstadoTarefa estadoTarefa;

    public Tarefas() {
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public EstadoTarefa getTarefa() {
        return estadoTarefa;
    }

    public void setTarefa(EstadoTarefa tarefa) {
        this.estadoTarefa = tarefa;
    }
}
