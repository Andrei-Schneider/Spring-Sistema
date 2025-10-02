package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class PacienteService {

    private int codigo = 7;
    private String nome = "Harry";
    private boolean status = true;

    public String obterDadosPaciente () {
        StringBuilder dadosPaciente = new StringBuilder();
        dadosPaciente.append("--- Dados do Paciente ---");
        dadosPaciente.append("Nome: ").append(this.nome);
        dadosPaciente.append("Código: ").append(this.codigo);

        if (this.status) {
            dadosPaciente.append("\nPACIENTE EM ALTA");
        } else {
            dadosPaciente.append("\nPACIENTE INTERNADO...");
        }
        return dadosPaciente.toString();
    }
}
