package controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.AlunoService;

import java.util.List;

@RestController
@RequestMapping(value = "/aluno")
public class AlunoController {

    @Autowired
    AlunoService service;

    @GetMapping(value = "")
    public List<String> getAll() {
        return service.getAll();
    }

    @GetMapping(value = "/{nome}")
    public String insert(@PathVariable String nome) {
        service.insert(nome);
        return nome + "foi inserido com sucesso!";

    }

    public String insert(String novoAluno) {

        if (this.aluno)

}
