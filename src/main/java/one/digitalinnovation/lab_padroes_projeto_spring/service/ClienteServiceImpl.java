package one.digitalinnovation.lab_padroes_projeto_spring.service;

import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import one.digitalinnovation.lab_padroes_projeto_spring.model.Cliente;
import one.digitalinnovation.lab_padroes_projeto_spring.model.ClienteRepository;
import one.digitalinnovation.lab_padroes_projeto_spring.model.Endereco;
import one.digitalinnovation.lab_padroes_projeto_spring.model.EnderecoRepository;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final EnderecoRepository enderecoRepository;
    private final ViaCepService viaCepService;

    public ClienteServiceImpl(
            ClienteRepository clienteRepository,
            EnderecoRepository enderecoRepository,
            ViaCepService viaCepService) {
        this.clienteRepository = clienteRepository;
        this.enderecoRepository = enderecoRepository;
        this.viaCepService = viaCepService;
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    @Override
    @Transactional
    public Cliente inserir(Cliente cliente) {
        return salvarClienteComCep(cliente);
    }

    @Override
    @Transactional
    public Optional<Cliente> atualizar(Long id, Cliente cliente) {
        return clienteRepository.findById(id)
                .map(clienteExistente -> {
                    cliente.setId(id);
                    return salvarClienteComCep(cliente);
                });
    }

    @Override
    @Transactional
    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }

    private Cliente salvarClienteComCep(Cliente cliente) {
        String cep = extrairCep(cliente);
        Endereco endereco = enderecoRepository.findById(cep)
                .orElseGet(() -> enderecoRepository.save(viaCepService.consultarCep(cep)));

        cliente.setEndereco(endereco);
        return clienteRepository.save(cliente);
    }

    private String extrairCep(Cliente cliente) {
        Objects.requireNonNull(cliente, "Cliente e obrigatorio.");
        Objects.requireNonNull(cliente.getEndereco(), "Endereco e obrigatorio.");
        Objects.requireNonNull(cliente.getEndereco().getCep(), "CEP e obrigatorio.");
        return cliente.getEndereco().getCep();
    }
}
