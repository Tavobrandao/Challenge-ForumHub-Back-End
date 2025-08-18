# Fórum Hub - Challenge Back End Alura

![Status](https://img.shields.io/badge/status-concluído-green)
![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-orange)
![Security](https://img.shields.io/badge/Security-JWT-blueviolet)

## Sobre o Projeto

**Fórum Hub** é uma API RESTful desenvolvida como parte do Challenge Back End do programa ONE (Oracle Next Education) em parceria com a Alura. O objetivo do projeto é criar o back-end de um fórum de discussões, permitindo que os usuários gerenciem tópicos de debate de forma segura e eficiente.

A API implementa um CRUD (Create, Read, Update, Delete) completo para os tópicos, seguindo as melhores práticas de desenvolvimento de APIs, incluindo validações, tratamento de erros e um sistema de autenticação e autorização robusto utilizando JSON Web Tokens (JWT).

---

## Funcionalidades Principais

* **Autenticação de Usuário:** Endpoint `/login` para autenticação stateless via JWT.
* **Gestão de Tópicos (CRUD):**
    * `CREATE`: Criar um novo tópico (requer autenticação).
    * `READ`: Listar todos os tópicos (com paginação) e detalhar um tópico específico por ID.
    * `UPDATE`: Atualizar as informações de um tópico existente (requer autenticação).
    * `DELETE`: Excluir um tópico do sistema (requer autenticação).
* **Validações:** Validação dos dados de entrada de acordo com as regras de negócio.
* **Tratamento de Erros:** Respostas de erro claras e padronizadas para diferentes cenários (ex: dados inválidos, recurso não encontrado, acesso negado).
* **Segurança:** Endpoints protegidos com Spring Security, garantindo que apenas usuários autenticados possam realizar operações sensíveis.

---

## Tecnologias Utilizadas

Este projeto foi construído com as seguintes tecnologias e ferramentas:

* **Linguagem:** Java 17
* **Framework:** Spring Boot 3
* **Persistência de Dados:** Spring Data JPA, Hibernate
* **Banco de Dados:** MySQL 8
* **Segurança:** Spring Security, JSON Web Token (JWT)
* **Gerenciador de Dependências:** Maven
* **Utilitários:** Lombok
* **Ferramenta de Testes:** Insomnia (ou Postman)

---

## Como Executar o Projeto Localmente

Siga os passos abaixo para configurar e executar o projeto em sua máquina.

### Pré-requisitos

* JDK 17 ou superior
* Maven 3.8 ou superior
* MySQL 8 ou superior
* Um cliente de API como [Insomnia](https://insomnia.rest/) ou [Postman](https://www.postman.com/)

### Passos

**1. Clone o Repositório:**
```bash
git clone https://github.com/seu-usuario/forumhub.git
cd forumhub
```

**2. Configure o Banco de Dados:**
- Acesse seu cliente MySQL e crie o banco de dados para a aplicação:
```SQL
CREATE DATABASE forumhub_db;
```
- Opcional: Popule as tabelas de usuarios e cursos com dados iniciais para poder criar tópicos.

**3. Configure a Aplicação:**
- Abra o arquivo src/main/resources/application.properties.
- Altere as seguintes propriedades com suas credenciais do MySQL:
```Properties
spring.datasource.username=seu_usuario_mysql
spring.datasource.password=sua_senha_mysql
```
- Importante: Altere também o segredo do JWT para um valor de sua preferência:
```Properties
 api.security.token.secret=seu_segredo_super_secreto_aqui
```
**4. Execute a Aplicação:**
- Você pode executar a aplicação pela sua IDE (IntelliJ, VS Code, etc.) ou via linha de comando com o Maven:
```Bash
mvn spring-boot:run
```
- A API estará disponível em http://localhost:8080.

## Endpoints da API
A seguir, a documentação dos endpoints disponíveis na API.

Para acessar os endpoints protegidos, primeiro realize a autenticação no endpoint /login e adicione o token recebido no cabeçalho Authorization das requisições seguintes, no formato Bearer <token>.

`POST /login`

- Descrição: Autentica um usuário e retorna um token JWT.
- Autenticação: Público.
- Request Body:
```JSON
{
  "email": "ana.silva@example.com",
  "senha": "123456"
}
```
- Success Response (200 OK):
```JSON
 {
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```
`POST /topicos`
- Descrição: Cria um novo tópico.
- Autenticação: Protegido (Requer Token).
- Request Body:
```JSON
{
  "titulo": "Dúvida sobre Spring Security",
  "mensagem": "Como configurar um filtro customizado?",
  "idAutor": 1,
  "idCurso": 1
}
```
- Success Response (201 Created): Retorna o tópico recém-criado.

`GET /topicos`

- Descrição: Lista todos os tópicos de forma paginada.
- Autenticação: Público (ou Protegido, dependendo da regra de negócio).
- Parâmetros de Query (Opcionais): ?size=5, ?page=0, ?sort=titulo,asc
- Success Response (200 OK): Retorna um objeto de página com a lista de tópicos.

`GET /topicos/{id}`

- Descrição: Detalha um tópico específico pelo seu ID.
- Autenticação: Público (ou Protegido).
- Success Response (200 OK): Retorna os dados completos do tópico.

`PUT /topicos/{id}`

- Descrição: Atualiza os dados de um tópico existente.
- Autenticação: Protegido (Requer Token).
- Request Body:
```JSON
{
  "titulo": "Título atualizado",
  "mensagem": "Mensagem atualizada",
  "status": "RESOLVIDO"
}
```
- Success Response (200 OK): Retorna os dados atualizados do tópico.
  DELETE /topicos/{id}
- Descrição: Exclui um tópico do sistema.
- Autenticação: Protegido (Requer Token).
- Success Response (204 No Content): Retorna uma resposta vazia.

## Estrutura do Projeto
O projeto foi organizado seguindo uma arquitetura limpa e modular, separando as responsabilidades em pacotes:

```
src/main/java/br/com/alura/forumhub
├── controller/       # Camada de Apresentação (Endpoints REST)
├── domain/           # Camada de Domínio (Entidades, DTOs, Enums, Repositórios)
│   ├── autenticacao/
│   ├── curso/
│   ├── topico/
│   └── usuario/
└── infra/            # Camada de Infraestrutura (Segurança, Exceções)
├── exception/
└── security/
```

## Autor
Feito por [Gustavo Brandão](https://www.linkedin.com/in/gustavobrandaobr)