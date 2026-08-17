# Template Hexagonal

Este projeto é um exemplo simples de uma API REST com arquitetura hexagonal (ports and adapters), usando Spring Boot e Java 25.

A ideia é separar o negócio da tecnologia:
- o núcleo da aplicação fica independente de banco, framework e HTTP
- o Spring apenas conecta as peças externas

![Arquitetura hexagonal](docs/hexagonal-architecture.svg)

## Como funciona

A aplicação expõe uma API REST para gerenciar usuários.

Fluxo principal:
1. O controller recebe a requisição
2. Converte o DTO em domínio
3. Chama a fachada
4. A fachada delega para os casos de uso
5. Os casos de uso validam a regra de negócio
6. O adaptador de saída salva os dados no banco

## Estrutura de pastas

### domain
Contém a parte mais importante do negócio.
- `model`: entidades do domínio
- `exceptions`: exceções de negócio

Exemplo: `Usuario` e `BusinessException`.

### application
Contém a lógica de aplicação e os contratos.
- `ports/in`: interfaces de entrada (o que o adaptador de entrada pode chamar)
- `ports/out`: interfaces de saída (o que o sistema precisa para persistir ou logar)
- `usecase`: regras de fluxo da operação
- `facade`: classe que orquestra os casos de uso

Exemplo: criar, listar, buscar, atualizar e deletar usuário.

### adapter
Contém as implementações externas.

#### adapter/in
- controllers
- DTOs de entrada/saída
- mapeadores

Aqui fica o Spring MVC e a API REST.

#### adapter/out
- persistência com JPA
- adapters de banco
- adapters de log

Aqui ficam as integrações com tecnologias externas, como H2 e logging.

### infra
Contém tudo que é infraestrutura/framework.
- `config`: beans e configuração do Spring
- `interceptor`: interceptadores de requisição
- `handle`: tratamento de exceções

## Endpoints

Base URL:
- `/api/v1/usuarios`

### POST `/api/v1/usuarios`
Cria um usuário.

### GET `/api/v1/usuarios`
Lista todos os usuários.

### GET `/api/v1/usuarios/{id}`
Busca um usuário por id.

### PUT `/api/v1/usuarios/{id}`
Atualiza um usuário.

### DELETE `/api/v1/usuarios/{id}`
Remove um usuário.

## Como rodar

No terminal, na raiz do projeto:

```bash
./mvnw spring-boot:run
```

A aplicação sobe na porta:
- `8080`

## Banco

O projeto usa H2 em memória por padrão, então não precisa de instalação extra.

## Observação

Este é um template simples para começar projetos em arquitetura hexagonal. Ele mantém a estrutura clara e fácil de evoluir.
