package one.digitalinnovation.lab_padroes_projeto_spring.service;

import java.util.Optional;

import one.digitalinnovation.lab_padroes_projeto_spring.model.Cliente;

public interface ClienteService {

    Iterable<Cliente> buscarTodos();

    Optional<Cliente> buscarPorId(Long id);

    Cliente inserir(Cliente cliente);

    Optional<Cliente> atualizar(Long id, Cliente cliente);

    void deletar(Long id);
}
