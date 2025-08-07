package com.Sistema_de_emprestimo.service;

import com.Sistema_de_emprestimo.EstadoTarefa;
import com.Sistema_de_emprestimo.model.Tarefas;
import com.Sistema_de_emprestimo.repository.TarefasRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TarefasService {

    private final TarefasRepository tarefasRepository;

    public TarefasService(TarefasRepository tarefasRepository) {
        this.tarefasRepository = tarefasRepository;
    }

    public Tarefas salvarTarefas(Tarefas tarefas){
        return (Tarefas) tarefasRepository.save(tarefas);
    }

    public List<Tarefas> listarTarefas(){
        return tarefasRepository.findAll();
    }

    public Optional procurarPorId(Long id){
        return tarefasRepository.findById(id);
    }

    public Optional<Tarefas> atualizarTarefas(Long id, Tarefas tarefas){
        Optional<Tarefas> tarefasOptional = tarefasRepository.findById(id);
        if (tarefasOptional.isPresent()){
            Tarefas tarefasExistentes = tarefasOptional.get();

            tarefasExistentes.setTitulo(tarefas.getTitulo());
            tarefasExistentes.setDescricao(tarefas.getDescricao());
            tarefasExistentes.setTarefa(tarefas.getTarefa());

            tarefasRepository.save(tarefasExistentes);
            return Optional.of(tarefasExistentes);
        }
        return tarefasOptional;
    }

    public void deletar(Long id){
        tarefasRepository.deleteById(id);
    }

    public Optional<Tarefas> concluirTarefa(Long id){
        Optional<Tarefas> tarefasOptional = tarefasRepository.findById(id);

        if (tarefasOptional.isPresent()){
            Tarefas tarefaExiste = tarefasOptional.get();
            tarefaExiste.setTarefa(EstadoTarefa.CONCLUIDO);
            tarefasRepository.save(tarefaExiste);
            return Optional.of(tarefaExiste);
        }
        return Optional.empty();
    }


}
