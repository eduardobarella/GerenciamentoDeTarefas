package com.barella.demo.services;

import com.barella.demo.models.TarefaModel;
import com.barella.demo.repositories.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {
    private TarefaRepository tarefaRepository;


    //GET
    public List<TarefaModel> listarTarefas() {
        return tarefaRepository.findAll();
    }
    //GET POR ID
    public TarefaModel buscarPorId(Long id) {
        return tarefaRepository.findById(id).orElseThrow();
    }
    //POST PRA CADASTRAR
    public TarefaModel cadastrarTarefa(TarefaModel tarefa) {
        return tarefaRepository.save(tarefa);
    }
    //DELETE
    public void excluirTarefa(Long id) {
        tarefaRepository.deleteById(id);
    }
}
