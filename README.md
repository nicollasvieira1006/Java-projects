# nicollasvieira1006 🇧🇷 Português | 🇺🇸 English

<p align="center">
  <a href="#-sobre-mim">Sobre Mim</a> •
  <a href="#🚀-projetos-em-destaque">Projetos em Destaque</a> •
  <a href="#🛠️-tech-stack">Tech Stack</a> •
  <a href="#🎯-objetivo-de-posicionamento">Objetivo de Posicionamento</a> •
  <a href="#📋-regras-de-execução">Regras de Execução</a>
</p>

---

## 👤 Sobre Mim

**Nicollas Vieira** — Desenvolvedor Java RPA com base sólida em Suporte Técnico e Infraestrutura.

**Trajetória:** Ingressou na área de tecnologia a partir de Suporte Técnico e Infraestrutura, com experiência em atendimento ao usuário, resolução de incidentes, gestão de redes e servidores. Fazendo a transição para desenvolvimento de software focado em automação e otimização de processos.

**Objetivo atual:** Consolidar portfólio no nível **Desenvolvedor Júnior → Pleno**, demonstrando maturidade de arquitetura, código limpo, testes, boas práticas de Git (commits semânticos, PRs, branches) e foco real em **otimização de tempo e redução de trabalho manual**.

---

## 🚀 Projetos em Destaque

Este repositório (`nicollasvieira1006/nicollasvieira1006`) é o **perfil profissional** central, contendo o projeto principal desenvolvido como parte do posicionamento Júnior → Pleno:

### 1. Orchestrator / Monitor de Automações RPA & Logs
- **Descrição:** Sistema completo de orquestração de robôs/scripts com API REST, persistência de execuções, classificação de erros e cálculo de tempo economizado por execução.
- **Stack:** Java 17, Spring Boot 3.2.2, PostgreSQL, Flyway, Maven
- **Diferenciais Pleno:** API REST bem estruturada com 15+ endpoints, DTOs, tratamento global de exceções (@ControllerAdvice), migrations com Flyway, testes unitários com JUnit 5/Mockito e configuração Docker Compose para subir tudo com 1 comando.
- **Arquitetura:** Camadas (Controller → Service → Repository → Entity), Patterns (Strategy, Template Method, MVC)
- **Endpoints Principais:** CRUD automações, execução de scripts, histórico de execuções, estatísticas (átivas/inativas/tempo economizado), health checks via Actuator
- **Link:** Este repositório (nicollasvieira1006/nicollasvieira1006)

---

### 2. Validador e Extrator Inteligente de Documentos/Boletos/Faturas *(Planejado)*
- **Descrição:** Automatiza a conferência financeira entre documentos PDF recebidos e valores esperados em lote, sanitizando caracteres ocultos, validando linha digitável/totais e gerando relatório de divergências em segundos.
- **Stack:** Java 17, Apache PDFBox, BigDecimal, Strategy/Template Method Patterns
- **Diferenciais Pleno:** Uso claro de Design Patterns, BigDecimal para precisão financeira, cobertura de testes para casos de borda e relatório final em JSON/CSV.
- **Status:** Planejado para próxima fase de desenvolvimento

---

### 3. CLI / Ferramenta de Produtividade para Desenvolvedores ou Suporte N2/N3 *(Planejado)*
- **Descrição:** Automatiza tarefas repetitivas de diagnóstico de ambiente, verificação de saúde de endpoints/bancos de dados e geração automática de relatórios técnicos de incidentes (Diagnóstico, Causa Raiz e Resolução).
- **Stack:** Python 3.11+, Click, Rich, Structlog, Pydantic
- **Diferenciais Pleno:** Código modular, configuração externa via .env / application.yml, logs estruturados e execução simples via terminal.
- **Status:** Planejado para próxima fase de desenvolvimento

---

## 🛠️ Tech Stack

| Categoria | Tecnologias |
|-----------|-------------|
| **Linguagem** | Java 17, Python 3 |
| **Frameworks** | Spring Boot 3.2.2, (Flutter/Dart), |
| **Build** | Maven, Git |
| **Bancos de Dados** | PostgreSQL, SQL Server |
| **Automação/Tests** | Selenium WebDriver, Playwright, JUnit 5, Mockito, pytest |
| **OCR/PDF** | Apache PDFBox |
| **Container** | Docker, Docker Compose |
| **Padrões/Design** | Strategy, Template Method, MVC, Clean Code |
| **Observabilidade** | Logs estruturados, Flyway, Spring Actuator |

---

## 🎯 Objetivo de Posicionamento

Consolidar portfólio no nível **Desenvolvedor Júnior avançando para Pleno**, demonstrando:

- ✅ Maturidade de arquitetura e decisões técnicas fundamentadas
- ✅ Código limpo, testes automatizados e boas práticas
- ✅ Commits semânticos e PRs bem estruturados
- ✅ Foco em otimização de tempo e redução de trabalho manual
- ✅ Portfólio bilíngue (PT-BR & EN) para recrutadores internacionais

---

## 📦 Como Executar Localmente

### Pré-requisitos

- Java 17 (OpenJDK ou Oracle)
- Maven 3.8+
- PostgreSQL (ou Docker)
- Git

### Passo a Passo

1. **Clone o repositório:**

   ```bash
   git clone https://github.com/nicollasvieira1006/nicollasvieira1006.git
   cd nicollasvieira1006
   ```

2. **Configure as variáveis de ambiente:**

   ```bash
   # Exemplo .env ou application.yml
   DATABASE_URL=jdbc:postgresql://localhost:5432/nicollasvieira1006
   DATABASE_USER=postgres
   DATABASE_PASSWORD=sua_senha
   ```

3. **Rode a aplicação com Maven:**

   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Ou use Docker Compose (subir tudo em 1 comando):**

   ```bash
   docker-compose up -d
   ```

---

## 💡 Exemplos de Uso (Requests/Outputs Reais)

### Exemplo 1: Health Check da API

```bash
curl -X GET http://localhost:8080/actuator/health \
  -H "Accept: application/json"
```

**Output esperado:**

```json
{
  "status": "UP",
  "components": {
    "database": {
      "status": "UP",
      "details": {
        "db": "postgresql",
        "memory": 384061234
      }
    }
  }
}
```

### Exemplo 2: Listar todas as automações registradas

```bash
curl -X GET http://localhost:8080/api/automations \
  -H "Accept: application/json"
```

**Output esperado:**

```json
[
  {
    "id": 1,
    "nome": "Robô de Login Portal X",
    "status": "ATIVO",
    "ultima_execucao": "2026-11-20T14:30:00Z",
    "tempo_economizado_minutos": 45
  },
  {
    "id": 2,
    "nome": "Validador de Boletos",
    "status": "INATIVO",
    "ultima_execucao": "2026-11-15T09:15:00Z",
    "tempo_economizado_minutos": 120
  }
]
```

---

## 🛣️ Roadmap de Evolução

| Fase | O que vem a seguir |
|------|---------------------|
| **Fase 1** (Atual) | Estruturação do perfil, README bilíngue, projeto Orchestrator RPA concluído |
| **Fase 2** | Refatorar `tamagotchi-saude` com multi-módulo, CI/CD, Dockerização completa |
| **Fase 3** | Implementar Validador de Documentos (Projeto 2) com OCR e Patterns |
| **Fase 4** | Criar CLI de Produtividade (Projeto 3) e público em PyPI/Chocolatey |
| **Fase 5** | Expandir portfolio com mais projetos de automação e otimização |
| **Fase 6** | Portfolio pessoal com casos de sucesso, métricas de automação e depoimentos |

---

<details closed>
<summary>🇺🇸 English Version</summary>

# nicollasvieira1006 🇧🇷 Portuguese | 🇺🇸 English

<p align="center">
  <a href="#-about-me">About Me</a> •
  <a href="#🚀-highlighted-projects">Highlighted Projects</a> •
  <a href="#tech-stack">Tech Stack</a> •
  <a href="#-positioning-objective">Positioning Objective</a> •
  <a href="#execution-rules">Execution Rules</a>
</p>

---

## 👤 About Me

**Nicollas Vieira** — Java RPA Developer with solid background in Technical Support and Infrastructure.

**Career Path:** Entered the tech field from Technical Support and Infrastructure, with experience in user support, incident management, network and server administration. Transitioning to software development focused on automation and process optimization.

**Current Goal:** Consolidate portfolio at the **Junior → Senior** level, demonstrating architecture maturity, clean code, testing, Git best practices (semantic commits, PRs, branches) and focus on **time optimization and manual work reduction**.

---

## 🚀 Highlighted Projects

This repository (`nicollasvieira1006/nicollasvieira1006`) is the **central professional profile**, containing the main project developed as part of the Junior → Senior positioning:

### 1. Orchestrator / RPA Automation Monitor & Logs
- **Description:** Complete robot/script orchestration system with REST API, execution persistence, error classification and time saved per execution calculation.
- **Stack:** Java 17, Spring Boot 3.2.2, PostgreSQL, Flyway, Maven
- **Senior Differentials:** Well-structured REST API with 15+ endpoints, DTOs, global exception handling (@ControllerAdvice), Flyway migrations, JUnit 5/Mockito tests and docker-compose.yml to start everything with one command.
- **Architecture:** Layers (Controller → Service → Repository → Entity), Patterns (Strategy, Template Method, MVC)
- **Main Endpoints:** CRUD automations, automation execution, execution history, statistics (active/inactive/time saved), health checks via Actuator
- **Link:** This repository (nicollasvieira1006/nicollasvieira1006)

---

### 2. Intelligent Document/Bill/Invoice Validator & Extractor *(Planned)*
- **Description:** Automates financial document verification between received PDFs and expected values in batch, sanitizing hidden characters, validating line readable totals and generating discrepancy reports in seconds.
- **Stack:** Java 17, Apache PDFBox, OCR, BigDecimal, Strategy/Template Method patterns
- **Senior Differentials:** Clear use of Design Patterns (Strategy/Template Method), BigDecimal for financial precision, edge case test coverage and final report in JSON/CSV.
- **Status:** Planned for next development phase

---

### 3. Developer/Productivity CLI Tool *(Planned)*
- **Description:** Automates repetitive environment diagnosis tasks, health checks for databases/endpoints and automatic technical incident report generation (Diagnosis, Root Cause and Resolution).
- **Stack:** Python 3.11+, .env / application.yml, structured logs
- **Senior Differentials:** Modular code, external configuration via .env / application.yml, structured logs and simple terminal execution.
- **Status:** Planned for next development phase

---

## 🛠️ Tech Stack

| Category | Technologies |
|----------|-------------|
| **Language** | Java 17, Python 3 |
| **Frameworks** | Spring Boot, (Flutter/Dart), |
| **Build** | Maven, Git |
| **Databases** | PostgreSQL, SQL Server |
| **Automation/Tests** | Selenium WebDriver, Playwright, JUnit 5, Mockito, pytest |
| **OCR/PDF** | Apache PDFBox |
| **Container** | Docker, Docker Compose |
| **Patterns/Design** | Strategy, Template Method, MVC, Clean Code |
| **Observability** | Structured logs, Flyway |

---

## 🎯 Positioning Objective

Consolidate portfolio at the **Junior → Senior** level, demonstrating:

- ✅ Architecture maturity and well-founded technical decisions
- ✅ Clean code, automated tests and best practices
- ✅ Semantic commits and well-structured PRs
- ✅ Focus on time optimization and manual work reduction
- ✅ Bilingual portfolio (PT-BR & EN) for international recruiters

---

## 📦 How to Run Locally

### Prerequisites

- Java 17 (OpenJDK or Oracle)
- Maven 3.8+
- PostgreSQL (or Docker)
- Git

### Step by Step

1. **Clone the repository:**

   ```bash
   git clone https://github.com/nicollasvieira1006/nicollasvieira1006.git
   cd nicollasvieira1006
   ```

2. **Configure environment variables:**

   ```bash
   # Example .env or application.yml
   DATABASE_URL=jdbc:postgresql://localhost:5432/nicollasvieira1006
   DATABASE_USER=postgres
   DATABASE_PASSWORD=your_password
   ```

3. **Run with Maven:**

   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Or use Docker Compose (start everything with one command):**

   ```bash
   docker-compose up -d
   ```

---

## 💡 Usage Examples (Real Requests/Outputs)

### Example 1: API Health Check

```bash
curl -X GET http://localhost:8080/actuator/health \
  -H "Accept: application/json"
```

**Expected Output:**

```json
{
  "status": "UP",
  "components": {
    "database": {
      "status": "UP",
      "details": {
        "db": "postgresql",
        "memory": 384061234
      }
    }
  }
}
```

### Example 2: List all registered automations

```bash
curl -X GET http://localhost:8080/api/automations \
  -H "Accept: application/json"
```

**Expected Output:**

```json
[
  {
    "id": 1,
    "name": "Portal X Login Robot",
    "status": "ACTIVE",
    "last_execution": "2026-11-20T14:30:00Z",
    "time_saved_minutes": 45
  },
  {
    "id": 2,
    "name": "Bill Validator",
    "status": "INACTIVE",
    "last_execution": "2026-11-15T09:15:00Z",
    "time_saved_minutes": 120
  }
]
```

---

## 🛣️ Roadmap Evolution

| Phase | What's Next |
|-------|-------------|
| **Phase 1** (Current) | Profile structuring, bilingual README, Orchestrator RPA project completed |
| **Phase 2** | Refactor `tamagotchi-saude` with multi-module, CI/CD, complete Dockerization |
| **Phase 3** | Implement Document Validator (Project 2) with OCR and Patterns |
| **Phase 4** | Create Productivity CLI (Project 3) and publish to PyPI/Chocolatey |
| **Phase 5** | Expand portfolio with more automation and optimization projects |
| **Phase 6** | Personal portfolio with success metrics, automation case studies and testimonials |

</details>

---

## 📋 Regras de Execução

- Nunca altere ou delete repositórios existentes sem mostrar o plano antes e pedir autorização explícita.
- Use **Conventional Commits** (`feat:`, `docs:`, `refactor:`, `test:`, `chore:`) em todas as alterações sugeridas ou executadas.
- Comece agora executando apenas a **Etapa 1 (Auditoria e Diagnóstico)** e apresente o relatório completo do que encontrou no GitHub.
- READMEs bilíngues (PT-BR & EN) são obrigatórios para todos os repositórios mantidos ou criados.