# Arquitetura Hexagonal com Java

Projeto de estudo e referência da **Arquitetura Hexagonal (Ports & Adapters)** utilizando **Spring Boot 3**, **MongoDB** e uma stack de observabilidade com **Prometheus + Grafana**.

---

## Tecnologias

- Java 17
- Spring Boot 3
- Spring Data MongoDB
- Spring Boot Actuator + Micrometer (Prometheus)
- Lombok
- Docker Compose

---

## Rodando o projeto

### Pré-requisitos

- Java 17+
- Maven 3.9+
- Docker + Docker Compose

### 1. Subir a infraestrutura

```bash
docker-compose up -d
```

| Serviço        | URL                         | Credenciais  |
|----------------|-----------------------------|--------------|
| MongoDB        | `localhost:27017`           | —            |
| Mongo Express  | http://localhost:8081       | admin / admin |
| Prometheus     | http://localhost:9090       | —            |
| Grafana        | http://localhost:3000       | admin / admin |

### 2. Rodar a aplicação

```bash
mvn spring-boot:run
```

A aplicação sobe em `http://localhost:8080`.

---

## Arquitetura

O projeto segue o padrão **Hexagonal Architecture**, onde o núcleo da aplicação (domínio e casos de uso) fica completamente isolado de detalhes externos como HTTP e banco de dados.

```
┌─────────────────────────────────────────────────────────┐
│                      ADAPTERS (IN)                      │
│              REST Controller / HTTP DTOs                │
└────────────────────────┬────────────────────────────────┘
                         │ usa
                         ▼
┌─────────────────────────────────────────────────────────┐
│                    PORTS (IN)                           │
│         CreateEmployeeUsecase (interface)               │
│         CreateEmployeeCommand  (record)                 │
└────────────────────────┬────────────────────────────────┘
                         │ implementado por
                         ▼
┌─────────────────────────────────────────────────────────┐
│                   DOMAIN / CORE                         │
│         CreateEmployeeService  (@Usecase)               │
│         EmployeeDomain  (record imutável)               │
└────────────────────────┬────────────────────────────────┘
                         │ usa
                         ▼
┌─────────────────────────────────────────────────────────┐
│                    PORTS (OUT)                          │
│         CreateEmployeePort (interface)                  │
└────────────────────────┬────────────────────────────────┘
                         │ implementado por
                         ▼
┌─────────────────────────────────────────────────────────┐
│                   ADAPTERS (OUT)                        │
│         EmployeeAdapter  (@Adapter)                     │
│         EmployeeEntity   (documento MongoDB)            │
│         IEmployeeRepository (MongoRepository)          │
└─────────────────────────────────────────────────────────┘
```

---

## Estrutura de pastas

```
src/main/java/br/com/souzadev/hexagonal/
│
├── HexagonalApplication.java              # Entry point Spring Boot
│
├── application/                           # Núcleo da aplicação
│   ├── domain/
│   │   ├── model/
│   │   │   └── EmployeeDomain.java        # Entidade de domínio (record imutável)
│   │   └── service/
│   │       └── CreateEmployeeService.java # Implementação do caso de uso
│   └── ports/
│       ├── in/                            # Portas de entrada (contratos do core)
│       │   ├── CreateEmployeeUsecase.java
│       │   ├── CreateEmployeeCommand.java
│       │   ├── GoalCommand.java
│       │   └── AssessementCommand.java
│       └── out/                           # Portas de saída (contratos de persistência)
│           └── CreateEmployeePort.java
│
├── adapter/                               # Adaptadores externos
│   ├── in/
│   │   └── web/                           # Adaptador HTTP (REST)
│   │       ├── EmployeeController.java    # Interface do controller
│   │       ├── EmployeeControllerImpl.java
│   │       └── dto/                       # DTOs de request/response
│   └── out/
│       └── persistence/                   # Adaptador de persistência (MongoDB)
│           ├── EmployeeAdapter.java
│           ├── model/
│           │   └── EmployeeEntity.java    # Documento MongoDB
│           └── repository/
│               └── IEmployeeRepository.java
│
└── infra/
    └── stereotype/                        # Anotações personalizadas
        ├── Usecase.java                   # Estereótipo para serviços de domínio
        └── Adapter.java                  # Estereótipo para adaptadores
```

---

## Observabilidade

As métricas da aplicação são expostas via `/actuator/prometheus` e coletadas pelo Prometheus a cada 5 segundos. O Grafana consome o Prometheus para montar dashboards.

Endpoints do Actuator disponíveis: `health`, `info`, `metrics`, `prometheus`.
