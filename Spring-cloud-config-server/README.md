## Spring Cloud Config Server

A standalone Spring Boot application demonstrating centralized externalized configuration management using **Spring Cloud Config Server**.

The Config Server retrieves application configuration from a GitHub-hosted Git repository and exposes it to Spring Boot microservices through the Spring Cloud Config Client.

### Architecture

```mermaid
flowchart TD
    subgraph GitHub
        Repo[(Configuration Git Repository)]
    end

    subgraph ConfigServerProject
        Server[Spring Cloud Config Server]
    end

    subgraph ClientApplication
        Client[Configuring-Microservice App]
    end

    Repo --> |Fetch configuration| Server
    Client -->|Request configuration at startup| Server
    Server -->|Return external configuration| Client
  
```

### How It Works

1. Configuration files are maintained in a GitHub-hosted Git repository.
2. Spring Cloud Config Server connects to the Git repository.
3. The Configuring Microservice requests its external configuration from the Config Server during startup.
4. The Config Server retrieves and returns the appropriate configuration.
5. The microservice uses the returned configuration to initialize its application context.

### Configuration Flow

```mermaid
sequenceDiagram
    participant App as Configuring-Microservice
    participant Server as Config Server
    participant Git as GitHub Config Repository

    App->>Server: Request application configuration
    Server->>Git: Fetch configuration
    Git-->>Server: Return configuration files
    Server-->>App: Return resolved configuration
    App->>App: Initialize using external configuration
```


### Related Projects

This Config Server is consumed by the `Configuring-Microservice` project in the parent repository.

```text
Parent Repository
│
├── Configuring-Microservice/
│       └── Spring Cloud Config Client
│
└── Spring-cloud-config-server/
        └── Spring Cloud Config Server
                │
                ▼
        GitHub Configuration Repository
```

## Technologies

- Java
- Spring Boot
- Spring Cloud Config Server
- Spring Cloud Config Client
- Maven
- Git
- GitHub
- YAML

## Purpose

This project demonstrates how centralized configuration management can decouple application configuration from application code, allowing multiple Spring Boot applications to consume configuration from a common external configuration source.