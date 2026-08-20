package one.digitalinnovation.lab_padroes_projeto_spring.service;

import one.digitalinnovation.lab_padroes_projeto_spring.model.Endereco;

public interface ViaCepService {

    Endereco consultarCep(String cep);
}
