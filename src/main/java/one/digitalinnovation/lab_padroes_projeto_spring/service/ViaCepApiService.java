package one.digitalinnovation.lab_padroes_projeto_spring.service;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import one.digitalinnovation.lab_padroes_projeto_spring.model.Endereco;

@Service
public class ViaCepApiService implements ViaCepService {

    private static final String VIA_CEP_URL = "https://viacep.com.br/ws/{cep}/json/";

    private final RestTemplate restTemplate;

    public ViaCepApiService(RestTemplateBuilder restTemplateBuilder) {
        this.restTemplate = restTemplateBuilder.build();
    }

    @Override
    public Endereco consultarCep(String cep) {
        return restTemplate.getForObject(VIA_CEP_URL, Endereco.class, cep);
    }
}
