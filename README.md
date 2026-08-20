# Lab Padrões de Projeto com Spring

Projeto desenvolvido em **Java com Spring Boot** para colocar em prática conceitos de **Design Patterns**, organização em camadas, persistência de dados e integração com uma API externa.

A aplicação disponibiliza uma **API REST para gerenciamento de clientes**. Durante o cadastro, o sistema consulta automaticamente os dados do endereço a partir do CEP utilizando o serviço **ViaCEP**.

## 🎯 Objetivo

O objetivo deste projeto é aplicar na prática conceitos estudados sobre **Padrões de Projeto (Design Patterns)** utilizando os recursos oferecidos pelo ecossistema Spring.

A aplicação demonstra conceitos como:

* Separação de responsabilidades;
* Injeção de dependências;
* Programação orientada a interfaces;
* Persistência de dados;
* Consumo de API externa;
* Criação de uma API REST;
* Tratamento de recursos utilizando `Optional`.

## 🛠️ Tecnologias utilizadas

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Maven
* REST API
* ViaCEP
* Git
* GitHub

## 🧩 Padrões e conceitos aplicados

### Facade

A aplicação fornece uma interface REST simples para operações que envolvem diferentes componentes internos.

O consumidor da API não precisa conhecer detalhes relacionados à persistência dos dados ou à comunicação com o ViaCEP.

O fluxo é abstraído pelas camadas da aplicação:

```text
Cliente
   ↓
ClienteRestController
   ↓
ClienteService
   ↓
ClienteServiceImpl
   ├── ClienteRepository
   ├── EnderecoRepository
   └── ViaCepService
            ↓
          ViaCEP
```

### Repository

Os repositories abstraem o acesso aos dados através do **Spring Data JPA**.

Exemplos:

```java
public interface ClienteRepository extends CrudRepository<Cliente, Long> {
}
```

```java
public interface EnderecoRepository extends CrudRepository<Endereco, String> {
}
```

Com isso, operações de persistência podem ser realizadas sem a necessidade de implementar manualmente consultas SQL para as operações básicas de CRUD.

### Injeção de Dependências

As dependências são fornecidas pelo Spring através de **injeção via construtor**.

Exemplo:

```java
public ClienteServiceImpl(
        ClienteRepository clienteRepository,
        EnderecoRepository enderecoRepository,
        ViaCepService viaCepService) {

    this.clienteRepository = clienteRepository;
    this.enderecoRepository = enderecoRepository;
    this.viaCepService = viaCepService;
}
```

Isso reduz o acoplamento entre as classes e facilita manutenção e testes.

### Programação orientada a interfaces

A integração de CEP é definida através da interface:

```java
public interface ViaCepService {

    Endereco consultarCep(String cep);
}
```

A implementação responsável pela comunicação com a API externa implementa esse contrato:

```java
@Service
public class ViaCepApiService implements ViaCepService {
    // implementação
}
```

Dessa forma, a camada de negócio depende da abstração `ViaCepService`, e não diretamente da implementação responsável pelo acesso ao ViaCEP.

## 🌎 Integração com ViaCEP

Durante o cadastro ou atualização de um cliente, o sistema recebe o CEP informado e verifica primeiro se o endereço já está armazenado.

O fluxo funciona da seguinte maneira:

```text
CEP informado
     ↓
EnderecoRepository
     ↓
Endereço existe?
   ↙            ↘
 SIM            NÃO
  ↓              ↓
Reutiliza      Consulta
endereço        ViaCEP
                  ↓
             Salva endereço
                  ↓
              Cliente
```

Isso evita consultas externas desnecessárias quando um endereço já está armazenado.

## 📁 Estrutura do projeto

```text
src/main/java
└── one.digitalinnovation.lab_padroes_projeto_spring
    │
    ├── controller
    │   └── ClienteRestController.java
    │
    ├── model
    │   ├── Cliente.java
    │   ├── Endereco.java
    │   ├── ClienteRepository.java
    │   └── EnderecoRepository.java
    │
    ├── service
    │   ├── ClienteService.java
    │   ├── ClienteServiceImpl.java
    │   ├── ViaCepService.java
    │   └── ViaCepApiService.java
    │
    └── LabPadroesProjetoSpringApplication.java
```

## 🔗 Endpoints

### Buscar todos os clientes

```http
GET /clientes
```

### Buscar cliente por ID

```http
GET /clientes/{id}
```

Exemplo:

```http
GET /clientes/1
```

### Cadastrar cliente

```http
POST /clientes
```

Exemplo de requisição:

```json
{
  "nome": "João Silva",
  "endereco": {
    "cep": "01001000"
  }
}
```

O sistema utiliza o CEP informado para buscar os demais dados do endereço.

### Atualizar cliente

```http
PUT /clientes/{id}
```

Exemplo:

```http
PUT /clientes/1
```

Body:

```json
{
  "nome": "João da Silva",
  "endereco": {
    "cep": "01001000"
  }
}
```

### Excluir cliente

```http
DELETE /clientes/{id}
```

Exemplo:

```http
DELETE /clientes/1
```

## ▶️ Como executar

### Pré-requisitos

É necessário possuir instalado:

* Java compatível com o projeto;
* Maven ou utilizar o Maven Wrapper incluído no projeto;
* Git, caso queira clonar o repositório.

Clone o projeto:

```bash
git clone https://github.com/felipecarvalhofran/lab-padroes-projeto-spring.git
```

Entre na pasta:

```bash
cd lab-padroes-projeto-spring
```

No Windows, execute utilizando o Maven Wrapper:

```bash
mvnw.cmd spring-boot:run
```

Ou, caso tenha Maven instalado:

```bash
mvn spring-boot:run
```

Depois que a aplicação iniciar, a API estará disponível por padrão em:

```text
http://localhost:8080
```

Os endpoints de clientes estarão em:

```text
http://localhost:8080/clientes
```

## 🧪 Testando a API

As requisições podem ser testadas utilizando ferramentas como **Postman** ou outro cliente HTTP.

Exemplo:

```http
POST http://localhost:8080/clientes
```

```json
{
  "nome": "Maria",
  "endereco": {
    "cep": "01001000"
  }
}
```

Depois:

```http
GET http://localhost:8080/clientes
```

## 📚 Aprendizados

Durante o desenvolvimento deste projeto foram praticados conceitos importantes do desenvolvimento Java e Spring, incluindo:

* Design Patterns;
* API REST;
* Spring Boot;
* Spring Data JPA;
* Injeção de dependências;
* Interfaces e abstrações;
* CRUD;
* Integração com APIs externas;
* Uso de `Optional`;
* Transações com `@Transactional`;
* Organização da aplicação em camadas.

## 📌 Sobre o projeto

Projeto desenvolvido como parte de um desafio prático de **Design Patterns com Java e Spring**, com adaptações e melhorias na estrutura e implementação para aprofundar os conhecimentos adquiridos durante os estudos.

## 👨‍💻 Autor

**Felipe Carvalho**

Estudante de Ciência da Computação e desenvolvedor em formação com foco em Java e desenvolvimento back-end.
