package com.Sistema_de_emprestimo.controller;

import com.Sistema_de_emprestimo.model.Tarefas;
import com.Sistema_de_emprestimo.service.TarefasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tarefas")
public class TarefasController {

    private final TarefasService tarefasService;

    public TarefasController(TarefasService tarefasService) {
        this.tarefasService = tarefasService;
    }

    @GetMapping
    public List<Tarefas>tarefasList(){
        return tarefasService.listarTarefas();
    }

    @GetMapping("/{id}")
    public Optional tarefasId(@PathVariable Long id){
        return tarefasService.procurarPorId(id);
    }

    @PostMapping
    public Tarefas salvarTarefas(@RequestBody Tarefas tarefas){
        return tarefasService.salvarTarefas(tarefas);
    }

    @PutMapping("/{id}")
    public Optional<Tarefas> atualizaTarefa(@PathVariable Long id, @RequestBody Tarefas tarefas){
        return tarefasService.atualizarTarefas(id,tarefas);
    }

    @PutMapping("/{id}/concluir")
    public ResponseEntity<Void> concluirTarefa(@PathVariable Long id){
        Optional<Tarefas> sucesso = tarefasService.concluirTarefa(id);
        if (sucesso.isPresent()) {
            return ResponseEntity.ok().build();
        }else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public void deletarTarefa(@PathVariable Long id){
        tarefasService.deletar(id);
    }


}
