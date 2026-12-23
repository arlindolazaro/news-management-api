# News Management API

API REST em Java e Spring Boot para gerir notícias, categorias, comentários e reações, com autenticação JWT e persistência relacional MySQL.

## Funcionalidades implementadas

- Registo e autenticação por email e palavra-passe, com emissão de JWT.
- Consulta, criação, atualização e remoção de notícias.
- Consulta e operações CRUD de categorias.
- Criação, listagem por notícia e remoção de comentários.
- Criação, listagem por notícia e remoção de reações.
- Acesso de leitura a notícias e categorias para utilizadores autenticados com perfil `READER` ou `WRITER`.
- Escrita de notícias e categorias restrita a `WRITER`; comentários e reações disponíveis a utilizadores autenticados.
- As contas registadas pela rota pública recebem o perfil `READER`; a atribuição de `WRITER` não é feita pelo cliente.

Não são implementados comentários em thread, rotas de contagem/últimos comentários, hierarquia de categorias nem listagem global de reações.

## Tecnologias

- Java 17
- Spring Boot 3.5
- Spring Web, Spring Security, Spring Data JPA e Hibernate
- Jakarta Validation
- MySQL e Flyway
- JWT (java-jwt), BCrypt e Lombok
- Maven Wrapper

## Requisitos

- JDK 17.
- MySQL acessível pela URL configurada.
- PowerShell no Windows ou shell compatível com Maven Wrapper.

## Configuração

Copie `.env.example` para `.env` e preencha os valores locais. O `.env` é carregado pela configuração Spring e está excluído do Git. Não reutilize os valores de exemplo como credenciais. Gere `API_SECURITY_TOKEN_SECRET` como valor aleatório e privado, com pelo menos 32 caracteres; se os valores anteriores já foram usados em ambientes reais, rode a palavra-passe e o segredo JWT.

As variáveis disponíveis são:

| Variável                        | Uso                       | Valor local de referência                                                   |
| ------------------------------- | ------------------------- | --------------------------------------------------------------------------- |
| `SPRING_DATASOURCE_URL`         | URL JDBC MySQL            | `jdbc:mysql://localhost:3306/newsapplication?createDatabaseIfNotExist=true` |
| `SPRING_DATASOURCE_USERNAME`    | Utilizador MySQL          | `root`                                                                      |
| `SPRING_DATASOURCE_PASSWORD`    | Palavra-passe MySQL       | Definir localmente                                                          |
| `API_SECURITY_TOKEN_SECRET`     | Chave de assinatura JWT   | Gerar localmente; obrigatória                                               |
| `API_SECURITY_TOKEN_EXPIRATION` | Duração do token em horas | `24`                                                                        |

## Instalação e execução

Na raiz do repositório, depois de configurar a base de dados e o ficheiro `.env`:

```powershell
.\mvnw.cmd test
.\mvnw.cmd spring-boot:run
```

A API inicia na porta `8080`. A documentação OpenAPI/Swagger está disponível em `http://localhost:8080/swagger-ui/index.html`.

## Endpoints

As rotas de autenticação são públicas. As restantes rotas exigem JWT, de acordo com os papéis descritos acima.

| Método   | Rota                              | Descrição                              |
| -------- | --------------------------------- | -------------------------------------- |
| `POST`   | `/auth/register`                  | Regista utilizador como `READER`       |
| `POST`   | `/auth/login`                     | Autentica e devolve JWT                |
| `GET`    | `/news`, `/news/{id}`             | Lista notícias ou consulta uma notícia |
| `POST`   | `/news`                           | Cria notícia (`WRITER`)                |
| `PUT`    | `/news/{id}`                      | Atualiza notícia (`WRITER`)            |
| `DELETE` | `/news/{id}`                      | Remove notícia (`WRITER`)              |
| `GET`    | `/categories`, `/categories/{id}` | Lista ou consulta categorias           |
| `POST`   | `/categories`                     | Cria categoria (`WRITER`)              |
| `PUT`    | `/categories/{id}`                | Atualiza categoria (`WRITER`)          |
| `DELETE` | `/categories/{id}`                | Remove categoria (`WRITER`)            |
| `GET`    | `/comments/news/{newsId}`         | Lista comentários de notícia           |
| `POST`   | `/comments`                       | Cria comentário                        |
| `DELETE` | `/comments/{id}`                  | Remove comentário                      |
| `GET`    | `/reactions/news/{newsId}`        | Lista reações de notícia               |
| `POST`   | `/reactions`                      | Cria reação                            |
| `DELETE` | `/reactions/{id}`                 | Remove reação                          |

## Testes

`./mvnw test` executa o teste de contexto e os testes unitários dos serviços. O teste de contexto utiliza H2 em memória e não requer uma instância MySQL.

## Estrutura

```text
news-management-api/
├── src/
│   ├── main/java/com/arlindolazaro/newsmanagement/
│   │   ├── config/
│   │   ├── controllers/
│   │   ├── domain/
│   │   ├── repositories/
│   │   ├── security/
│   │   └── services/
│   ├── main/resources/application.properties
│   ├── test/java/com/arlindolazaro/newsmanagement/
│   └── test/resources/application.properties
├── .env.example
├── mvnw / mvnw.cmd
├── pom.xml
└── README.md
```

## Capturas de ecrã

- Swagger UI: _a adicionar_
- Exemplo de resposta da API: _a adicionar_

## Licença e créditos

O projeto está sob a licença MIT; consulte [LICENSE](LICENSE). O Maven Wrapper mantém os avisos e créditos Apache 2.0 incluídos nos próprios scripts. As licenças das dependências de terceiros são mantidas nos metadados Maven.

## Repositório

[github.com/arlindolazaro/news-management-api](https://github.com/arlindolazaro/news-management-api)
