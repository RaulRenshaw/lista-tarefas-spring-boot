package com.Sistema_de_emprestimo.repository;

import com.Sistema_de_emprestimo.model.Tarefas;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TarefasRepository extends JpaRepository<Tarefas, Long>{
}
