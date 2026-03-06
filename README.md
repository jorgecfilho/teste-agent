# Projeto Spring Boot - Ping API

API simples em Spring Boot com um endpoint de **health check** (`/ping`), pronta para ser executada em **Docker**.

## Estrutura

- **Java**: 17  
- **Build**: Maven  
- **Framework**: Spring Boot 3  
- **Endpoint principal**:
  - `GET /ping` → retorna um JSON simples com status.

## Rodando localmente (sem Docker)

Pré-requisitos:
- Java 17 instalado
- Maven instalado

No diretório do projeto:

```bash
mvn spring-boot:run
```

Acesse em:

- `http://localhost:8080/ping`

Resposta esperada (exemplo):

```json
{
  "status": "ok",
  "message": "pong"
}
```

## Build e execução com Docker

### 1. Build da imagem

No diretório raiz do projeto:

```bash
docker build -t spring-ping .
```

### 2. Executar o container

```bash
docker run --rm -p 8080:8080 --name spring-ping-app spring-ping
```

### 3. Testar o endpoint

Em outro terminal ou no navegador:

```bash
curl http://localhost:8080/ping
```

Você deverá ver o mesmo JSON de resposta.


