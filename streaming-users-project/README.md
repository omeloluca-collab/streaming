# Projeto - Gerenciamento de Usuários de um Serviço de Streaming

Projeto pronto em **Java 17 + Spring Boot + JPA + MySQL**, com foco em:

- controle de sessão do usuário
- criptografia de senha com BCrypt
- persistência em banco de dados
- regras de negócio do streaming
- TDD com testes unitários

## Tecnologias

- Java 17
- Spring Boot 3.5.13
- Spring Web
- Spring Data JPA
- Spring Validation
- Spring Security Crypto
- MySQL
- JUnit 5
- Mockito

## Regras de negócio implementadas

1. Apenas usuários do tipo `ASSINANTE` podem escolher ou migrar de plano.
2. O e-mail do usuário deve ser único.
3. A senha é salva criptografada com BCrypt.
4. O login cria uma sessão HTTP.
5. O logout invalida a sessão.
6. Apenas usuário logado pode assistir conteúdo.
7. Conteúdo com classificação etária respeita a idade do usuário.
8. O histórico registra cada visualização, inclusive repetições.
9. Conteúdos com plano mínimo exigem assinatura compatível.

## Estrutura do projeto

```text
src/main/java/com/anderson/streamingusers
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
└── service
```

## Como rodar

### 1. Criar o banco no MySQL

```sql
CREATE DATABASE streaming_db;
```

### 2. Configurar usuário e senha do banco

O projeto usa estas variáveis com valor padrão:

- `DB_URL`
- `DB_USER`
- `DB_PASSWORD`

Se quiser rodar localmente sem mexer no arquivo, pode usar os padrões:

- URL: `jdbc:mysql://localhost:3306/streaming_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo`
- usuário: `root`
- senha: `root`

### 3. Executar a aplicação

```bash
mvn spring-boot:run
```

### 4. Rodar os testes

```bash
mvn test
```

## Endpoints principais

### Cadastro de usuário

`POST /usuarios`

```json
{
  "nome": "Anderson",
  "email": "anderson@email.com",
  "senha": "123456",
  "idade": 20,
  "tipoConta": "ASSINANTE"
}
```

### Escolher ou migrar plano

`PATCH /usuarios/{id}/plano`

```json
{
  "plano": "PREMIUM"
}
```

### Login

`POST /auth/login`

```json
{
  "email": "anderson@email.com",
  "senha": "123456"
}
```

### Logout

`POST /auth/logout`

### Ver usuário logado

`GET /auth/me`

### Cadastrar conteúdo

`POST /conteudos`

```json
{
  "titulo": "Filme 18+",
  "classificacaoEtaria": "DEZOITO",
  "planoMinimo": "PREMIUM"
}
```

### Assistir conteúdo

`POST /streaming/assistir/{conteudoId}`

### Listar histórico do usuário logado

`GET /streaming/historico`

## Fluxo sugerido para demonstrar o projeto

1. Cadastrar um usuário assinante.
2. Fazer login.
3. Escolher um plano.
4. Cadastrar um conteúdo.
5. Assistir o conteúdo.
6. Consultar o histórico.

## Observação importante

Para deixar o projeto alinhado com o enunciado, o controle de autenticação foi feito com **sessão HTTP**, não com JWT.
