## Spring Boot & Spring Cloud – Microservices Project


### Projects

This repository contains three independent projects/demos:

| Project | Description |
|---|---|
| `HotelRatingSystem` | Spring Cloud microservices application |
| `Configuring-Microservice` | Demonstrates externalized configuration using Spring Cloud Config Server |
| `ResilienceDemo` | Demonstrates application resilience patterns using Resilience4j |

---

### 1. Hotel Rating System

A microservices-based system built using Spring Boot and Spring Cloud to demonstrate how multiple independent services—User, Hotel, and Rating—work together through an API Gateway, with centralized configuration management and service discovery.


The system consists of three core business services:

- **User Service:** Manages user-related operations and aggregates hotel and rating information by communicating with the other services.
- **Hotel Service:** Manages hotel information and stores its data in PostgreSQL.
- **Rating Service:** Manages hotel ratings and stores its data in MongoDB.

The services use **Eureka Service Discovery** for service registration and discovery, allowing them to locate one another dynamically. **OpenFeign** is used for declarative inter-service communication, simplifying HTTP calls between microservices.

An **API Gateway** acts as the entry point for client requests and routes them to the appropriate backend services.

The project also demonstrates centralized configuration management through Spring Cloud Config Server, with configuration files maintained in a GitHub repository.

**Redis** is used for caching at multiple levels:
- Hotel Service caches hotel data retrieved from PostgreSQL.
- Rating Service caches rating data retrieved from MongoDB.
- User Service caches the hotel and rating responses it receives from the respective services.

For fault tolerance and resilience, the system incorporates mechanisms such as **Circuit Breaker, Rate Limiting, Retry, and Time Limiter**. These help manage failures, control request rates, handle transient errors, and limit the time spent waiting for remote service responses.

### Architecture

![Architecture](architecture.png)


### Components

| Component | Responsibility |
|---|---|
| API Gateway | Entry point for client requests and routing to backend services |
| Eureka Server | Service registration and discovery |
| OpenFeign | Declarative communication between microservices |
| Configuration Server | Centralized external configuration management |
| MySQL | Persistent storage for User Service |
| PostgreSQL | Persistent storage for Hotel Service |
| MongoDB | Persistent storage for Rating Service |
| Redis | Caching at the User, Hotel, and Rating Service levels |
| Circuit Breaker | Prevents repeated calls to an unhealthy service |
| Rate Limiter | Controls the rate of incoming requests |
| Retry | Retries operations when transient failures occur |
| Time Limiter | Restricts how long an operation is allowed to run |


### Configuration Management

The application uses a centralized configuration repository hosted on GitHub.

The `HotelRatingSystemConfigData` repository contains configuration files for individual services and environment-specific profiles.

```mermaid
flowchart TD
    GitHub[HotelRatingSystemConfigData - GitHub]
    ConfigServer[Configuration Server]
    subgraph Services
        Gateway[API Gateway]
        User[User Service]
        Hotel[Hotel Service]
        Rating[Rating Service]
    end

    GitHub --> ConfigServer
    ConfigServer --> Gateway
    ConfigServer --> User
    ConfigServer --> Hotel
    ConfigServer --> Rating
```


### Project Structure

```text
HotelRatingSystem/
├── API-Gateway/
├── Configuration-Server/
├── Hotel-Service/
├── Rating-Service/
├── ServiceDiscovery-Service/
├── User-Service/
HotelRatingSystemConfigData/
```

---

### 2. Configuring Microservice

A separate demonstration project exploring centralized configuration management using Spring Cloud Config.

Unlike the Hotel Rating System, this project uses the standalone `Spring-cloud-config-server` project located at the repository root.

### Architecture

```mermaid
flowchart TD
    GitHub[(GitHub Configuration Repository)]
    ConfigServer[Spring-Cloud-Config-Server]
    Client[Configuring Microservice]

    GitHub -->|Fetch configuration| ConfigServer
    Client -->|Configuration request at startup| ConfigServer
    ConfigServer -->|Returns configuration| Client
```

This demonstrates the separation of application configuration from application code.

---

### 3. Resilience Demo

A standalone project demonstrating application resilience patterns using **Resilience4j**.

The project explores techniques for handling failures and improving the reliability of distributed applications.

---

### Technologies

- Java
- Spring Boot
- Spring Cloud
- Spring Cloud Config
- Spring Cloud Gateway
- Service Discovery
- Resilience4j
- Maven
- YAML
- Redis
- MySQL
- PostgreSQL
- MongoDB

### Repository Structure

```text
.
├── Configuring-Microservice/
├── HotelRatingSystem/
│   ├── API-Gateway/
│   ├── Configuration-Server/
│   ├── Hotel-Service/
│   ├── Rating-Service/
│   ├── ServiceDiscovery-Service/
│   └── User-Service/
├── HotelRatingSystemConfigData/
├── ResilienceDemo/
└── Spring-cloud-config-server/
```

**Note:** These are independent projects and demonstrations, not a single application that needs to be started together.