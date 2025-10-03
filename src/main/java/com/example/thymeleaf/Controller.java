package com.example.thymeleaf;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@org.springframework.stereotype.Controller
public class Controller {

    private List<Tarefa> listaTarefas = new ArrayList<>();

    @GetMapping("/criar")
    public String index(){
        return "index";
    }

    @PostMapping("/criar")
    public String cadastrarTarefa(Tarefa tarefa){

        Long id = listaTarefas.size() + 1L;
        Tarefa novaTarefa = new Tarefa(id, tarefa.getNome(), tarefa.getDescricao());
        listaTarefas.add(novaTarefa);

        return "redirect:/listar";
    }

    @GetMapping("/listar")
    public ModelAndView listarTarefas(){
        ModelAndView mv = new ModelAndView("listaTarefas");
        mv.addObject("tarefas", listaTarefas);
        return mv;
    }
}
