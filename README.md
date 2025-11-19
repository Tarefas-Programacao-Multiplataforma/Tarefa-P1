# Módulo 1 – API de Pessoas

O módulo implementa uma API REST para gerenciamento de pessoas, organizada em uma arquitetura em camadas (domain, application e api) e utilizando Spring Boot 3, PostgreSQL e boas práticas de logging e tratamento de erros.

Principais características:
- **Domain**: definição das entidades de negócio, como `Person`.
- **Application**: regras de negócio e serviços, como `PersonService`, além de abstrações para repositórios e logging.
- **API**: camada de exposição HTTP com Spring Boot (controllers, DTOs, configuração e integração com banco de dados).
- **Persistência**: utilização de Spring Data JPA com PostgreSQL, incluindo soft delete via anotações do Hibernate.
- **Observabilidade/Logging**: configuração de logs com Logback, integração com Graylog via GELF e tratamento global de exceções.

## Motivos da implementação

A implementação deste módulo foi motivada por:

1. **Aplicar conceitos de arquitetura em camadas**: separar responsabilidades entre domínio, aplicação e interface (API), facilitando testes, manutenção e evolução do sistema.
2. **Praticar o uso de Spring Boot e Spring Data JPA**: construir uma API REST realista com persistência em banco relacional, validação de dados e configuração de ambiente via Docker.
3. **Explorar boas práticas de logging e monitoramento**: enviar logs estruturados para o Graylog, permitindo análise centralizada, rastreabilidade de requisições e diagnóstico mais rápido de problemas.
4. **Demonstrar tratamento robusto de erros**: uso de DTOs de erro padronizados (`ErrorResponse`) e um `GlobalExceptionHandler` para padronizar respostas HTTP em casos de validação e exceções gerais.
5. **Preparar o sistema para expansão**: a organização em módulos (`domain`, `application`, `api`) permite reutilizar regras de negócio em outros contextos (por exemplo, outros front-ends ou serviços) e facilita a inclusão de novos casos de uso.

## Estrutura geral dos módulos

- `domain/`: contém as entidades de domínio (por exemplo, `Person`).
- `application/`: contém serviços (`PersonService`), modelos auxiliares (`Page`) e interfaces como `PersonRepository` e `Logger`.
- `api/`: contém controllers (`PersonController`), DTOs (`CreatePersonDto`, `PersonDto`), entidades JPA (`PersonEntity`), repositórios concretos (`PersonRepositoryImpl`), configuração (`PersonConfig`), logging (`Slf4jLogger`) e arquivos de configuração (`application.properties`, `logback-spring.xml`).

## Endpoints principais

- `GET /api/v1/persons` – lista pessoas com paginação via `offset` e `limit`.
- `GET /api/v1/persons/{id}` – busca uma pessoa por ID.
- `POST /api/v1/persons` – cria uma nova pessoa.
- `PUT /api/v1/persons/{id}` – atualiza os dados de uma pessoa.
- `DELETE /api/v1/persons/{id}` – realiza soft delete da pessoa.

## Ambiente e dependências

- Java 21
- Spring Boot 3
- PostgreSQL 17 (via `docker-compose.yml`)
- MongoDB e OpenSearch/Graylog para observabilidade de logs

## Como executar (resumo)

1. Subir os serviços de apoio (PostgreSQL, MongoDB, OpenSearch, Graylog):

   ```bash
   docker-compose up -d
   ```

2. Buildar os módulos e executar a aplicação API (módulo `api`) via Maven:

   ```bash
   ./mvnw clean install
   ./mvnw -pl api spring-boot:run
   ```

3. Acessar a API em `http://localhost:8080/api/v1/persons`.

4. Acessar a interface do Graylog com usuário "admin" e senha "12345678" em `http://localhost:9000/` para visualizar os logs.
