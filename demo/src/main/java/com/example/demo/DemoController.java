package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/inicio")

public class DemoController {

    @Autowired
    PacienteService pacienteService;

    @GetMapping(value = "/inicio")
    public String inicio() {
        return "Seja bem vindo ao Sistema Demonstração";
    }

    @GetMapping(value = "/boas-vindas")
    public String boasVindas() {
        return "Seja bem vindo ao Sistema Demonstração!";
    }

    @GetMapping(value = "/setor")
    public int obterCodigoSetor() {
        return 7;
    }

    @GetMapping(value = "/paciente")
    public String obterDadosPaciente () {
        return pacienteService.obterDadosPaciente();
    }

}
