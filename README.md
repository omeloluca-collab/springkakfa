# Projeto Prático - Spring Boot com Kafka

Este projeto atende ao exercício pedido:

- adicionar dependências do Spring Kafka em um projeto Spring Boot;
- configurar o `application.yml` com o servidor Kafka;
- criar uma classe **Producer**;
- criar uma classe **Consumer**;
- criar um endpoint REST para enviar mensagens;
- testar a aplicação.

## Tecnologias usadas

- Java 17
- Spring Boot 3.3.13
- Spring Web
- Spring Kafka
- Maven
- JUnit 5
- Embedded Kafka para teste automatizado

## Estrutura principal

```text
src/main/java/com/anderson/kafkapratica
├── config
│   └── KafkaTopicConfig.java
├── controller
│   └── MessageController.java
├── dto
│   └── MessageRequest.java
├── exception
│   └── GlobalExceptionHandler.java
├── service
│   ├── KafkaConsumerService.java
│   └── KafkaProducerService.java
└── KafkaPraticaApplication.java
```

## Configuração do Kafka

Arquivo: `src/main/resources/application.yml`

- broker configurado em `localhost:9092`
- tópico configurado em `mensagens-topic`
- group id configurado em `mensagens-group`

## Endpoint disponível

### Enviar mensagem

**POST** `http://localhost:8080/api/messages`

Body JSON:

```json
{
  "message": "Olá Kafka!"
}
```

### Consultar última mensagem consumida

**GET** `http://localhost:8080/api/messages/last-consumed`

## Como rodar o projeto

### 1. Entrar na pasta do projeto

```bash
cd spring-kafka-pratica
```

### 2. Rodar os testes

Esse projeto já possui teste automatizado com Kafka embarcado:

```bash
mvn test
```

### 3. Subir a aplicação

```bash
mvn spring-boot:run
```

## Como testar manualmente

Você precisa ter um Kafka rodando em `localhost:9092`.

Depois de subir a aplicação, envie uma mensagem com:

### cURL

```bash
curl -X POST http://localhost:8080/api/messages \
  -H "Content-Type: application/json" \
  -d '{"message":"Mensagem enviada pelo endpoint"}'
```

Depois consulte:

```bash
curl http://localhost:8080/api/messages/last-consumed
```

## Teste no Postman

O arquivo `postman_collection.json` já está incluído no projeto.

Importe esse arquivo no Postman e execute:

1. **Enviar mensagem**
2. **Buscar última consumida**

## Como subir no GitHub

### 1. Criar um repositório público no GitHub
Exemplo: `spring-kafka-pratica`

### 2. No terminal, dentro da pasta do projeto:

```bash
git init
git add .
git commit -m "feat: projeto pratica spring kafka"
git branch -M main
git remote add origin https://github.com/SEU-USUARIO/spring-kafka-pratica.git
git push -u origin main
```

## O que entregar

Depois de publicar no GitHub, envie o link do repositório público no campo de entrega.

Exemplo:

```text
https://github.com/SEU-USUARIO/spring-kafka-pratica
```
