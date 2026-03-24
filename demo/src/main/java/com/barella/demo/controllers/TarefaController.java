package com.barella.demo.controllers;

import com.barella.demo.models.TarefaModel;
import com.barella.demo.repositories.TarefaRepository;
import com.barella.demo.services.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @GetMapping
    public ResponseEntity<List<TarefaModel>> listarTarefas() {
        List<TarefaModel> lista = tarefaService.listarTarefas();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarefaModel> buscarPorId(@PathVariable Long id) {
        TarefaModel tarefa = tarefaService.buscarPorId(id);
        return ResponseEntity.ok(tarefa);
    }

    @PostMapping
    public ResponseEntity<TarefaModel> cadastrarTarefa(@RequestBody TarefaModel tarefa) {
        TarefaModel novaTarefa = tarefaService.cadastrarTarefa(tarefa);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(novaTarefa.getId())
                .toUri();

        return ResponseEntity.created(uri).body(novaTarefa);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<TarefaModel> removerTarefa(@PathVariable Long id) {
        tarefaService.excluirTarefa(id);
        return ResponseEntity.noContent().build();
    }

}
