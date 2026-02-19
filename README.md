# Microsserviços com Java e Spring Cloud

Repositório que contém o serviço principal do curso de microsserviços em Java da Rocketseat.

## 📋 Sobre o Projeto

Este projeto é uma aplicação de microsserviços desenvolvida em Java utilizando **Spring Boot** e **Spring Cloud**, seguindo as melhores práticas de arquitetura distribuída e padrões de microsserviços.

## 🏗️ Arquitetura

O projeto é composto pelos seguintes microsserviços:

### **Main (Servidor Principal)**
- **Eureka Server**: Service Discovery para registro e descoberta de serviços
- **Config Server**: Servidor de configuração centralizada

### **Tasks (Gerenciamento de Tarefas)**
- Microsserviço responsável pelo gerenciamento de tarefas
- Eureka Client para registro no service discovery
- OpenFeign para comunicação entre serviços
- JPA com H2 Database para persistência

### **Notification (Notificações)**
- Microsserviço responsável pelo envio de notificações
- Eureka Client para registro no service discovery
- OpenFeign para comunicação entre serviços

## 🚀 Tecnologias

### Core
- **Java 21**
- **Spring Boot 4.0.2**
- **Spring Cloud 2025.1.0**
- **Maven**

### Spring Cloud Components
- **Eureka Server/Client**: Service Discovery e registro de serviços
- **Spring Cloud Config**: Configuração centralizada
- **OpenFeign**: Cliente HTTP declarativo para comunicação entre microsserviços
- **Lombok**: Redução de código boilerplate

### Banco de Dados
- **H2 Database**: Banco de dados em memória para o serviço de tarefas

### Infraestrutura
- **Docker**
- **Docker Compose**

## 📂 Estrutura do Projeto

```
microsservi-os-com-Java/
├── main/              # Eureka Server + Config Server
├── tasks/             # Microsserviço de tarefas
├── notification/      # Microsserviço de notificações
├── config/            # Configurações centralizadas
└── docker-compose.yaml
```

## ⚙️ Como Executar

### Pré-requisitos
- Java JDK 21 ou superior
- Maven 3.6+
- Docker e Docker Compose (opcional)

### Executando com Docker Compose

1. Clone o repositório:
```bash
git clone https://github.com/GuihCFerreira/microsservi-os-com-Java.git
cd microsservi-os-com-Java
```

2. Inicie os serviços com Docker Compose:
```bash
# Iniciar todos os serviços em modo detached (background)
docker compose up -d

# Ou iniciar e acompanhar os logs
docker compose up
```

3. Verificar o status dos containers:
```bash
docker compose ps
```

4. Visualizar os logs:
```bash
# Ver logs de todos os serviços
docker compose logs -f

# Ver logs de um serviço específico
docker compose logs -f main
docker compose logs -f tasks
docker compose logs -f notification
```

5. Parar os serviços:
```bash
# Parar os containers
docker compose stop

# Parar e remover os containers
docker compose down

# Parar, remover containers e volumes
docker compose down -v
```

### Executando Localmente

1. Inicie o **Main Service** (Eureka + Config Server):
```bash
cd main
mvn spring-boot:run
```

2. Inicie o **Tasks Service**:
```bash
cd tasks
mvn spring-boot:run
```

3. Inicie o **Notification Service**:
```bash
cd notification
mvn spring-boot:run
```

## 🌐 Endpoints

- **Eureka Dashboard**: `http://localhost:8761`
- **Tasks Service**: `http://localhost:8081` (porta pode variar)
- **Notification Service**: `http://localhost:8082` (porta pode variar)

## 🔧 Configuração

As configurações dos microsserviços são gerenciadas de forma centralizada pelo **Spring Cloud Config Server**. Os arquivos de configuração estão localizados na pasta `config/`.

## 📚 Padrões Utilizados

- **Service Discovery**: Registro e descoberta automática de serviços
- **Configuração Centralizada**: Gerenciamento de configurações em um único ponto
- **Client-Side Load Balancing**: Balanceamento de carga no lado do cliente
- **Comunicação REST**: Comunicação entre microsserviços via OpenFeign

## 👨‍💻 Desenvolvedor

Desenvolvido por **Guilherme Ferreira** durante o curso de Microsserviços com Java da **Rocketseat** com a instrutora **Fernanda Kipper**.

## 📄 Licença

Este projeto foi desenvolvido como parte do curso de microsserviços em Java da Rocketseat.
