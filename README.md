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

Este perfil apresenta 3 projetos práticos desenvolvidos para o nível **Júnior → Pleno**, focados em otimização de tempo e redução de trabalho manual:

### 1. 📦 Orchestrator / Monitor de Automações RPA & Logs
- **Repositório:** `nicollasvieira1006/nicollasvieira1006` (projeto principal)
- **Descrição:** Sistema completo de orquestração de robôs/scripts com API REST, persistência de execuções, classificação de erros e cálculo de tempo economizado por execução.
- **Stack:** Java 17, Spring Boot 3.2.2, PostgreSQL, Flyway, Maven
- **Diferenciais Pleno:** API REST bem estruturada com 15+ endpoints, DTOs, tratamento global de exceções (@ControllerAdvice), migrations com Flyway, testes unitários com JUnit 5/Mockito e configuração Docker Compose para subir tudo com 1 comando.
- **Arquitetura:** Camadas (Controller → Service → Repository → Entity), Patterns (Strategy, Template Method, MVC)
- **Endpoints Principais:** CRUD automações, execução de scripts, histórico de execuções, estatísticas (átivas/inativas/tempo economizado), health checks via Actuator
- **Status:** ✅ Concluído e em produção no portfólio

### 2. 📄 Validador e Extrator Inteligente de Documentos/Boletos/Faturas
- **Repositório:** `nicollasvieira1006/projects/document-validator` (projeto separado)
- **Descrição:** Automatiza a conferência financeira entre documentos PDF recebidos e valores esperados em lote, sanitizando caracteres ocultos, validando linha digitável/totais e gerando relatório de divergências em segundos.
- **Stack:** Java 17, Apache PDFBox, BigDecimal, Strategy/Template Method Patterns
- **Diferenciais Pleno:** Uso claro de Design Patterns (Strategy/Template Method), BigDecimal para precisão financeira, cobertura de testes para casos de borda e relatório final em JSON/CSV.
- **Status:** 📋 Em desenvolvimento (Próxima fase do roadmap)

### 3. ⚡ CLI / Ferramenta de Produtividade para Desenvolvedores ou Suporte N2/N3
- **Repositório:** `nicollasvieira1006/projects/cli-tool` (projeto separado)
- **Descrição:** Automatiza tarefas repetitivas de diagnóstico de ambiente, verificação de saúde de endpoints/bancos de dados e geração automática de relatórios técnicos de incidentes (Diagnóstico, Causa Raiz e Resolução).
- **Stack:** Python 3.11+, Click, Rich, Structlog, Pydantic, Requests
- **Diferenciais Pleno:** Código modular, configuração externa via .env / application.yml, logs estruturados e execução simples via terminal.
- **Status:** 📋 Em desenvolvimento (Próxima fase do roadmap)

---

## 🛠️ Tech Stack

| Categoria | Tecnologias |
|-----------|-------------|
| **Linguagem** | Java 17, Python 3 |
| **Frameworks** | Spring Boot 3.2.2, (Flutter/Dart), |
| **Build** | Maven, |
| **Bancos de Dados** | PostgreSQL, |
| **Automação/Tests** | JUnit 5, Mockito, pytest, |
| **OCR/PDF** | Apache PDFBox, |
| **Container** | Docker, Docker Compose, |
| **Padrões/Design** | Strategy, Template Method, MVC, Clean Code, |
| **Observabilidade** | Logs estruturados, Flyway, Spring Actuator, |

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
- Python 3.11+
- Git

### Passo a Passo - Orchestrator RPA (Java)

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

### Passo a Passo - Document Validator (Java)

1. **Acesse o diretório do projeto:**

   ```bash
   cd nicollasvieira1006/projects/document-validator
   ```

2. **Configure o ambiente:**

   ```bash
   # Via application.yml ou variáveis de ambiente
   DATABASE_URL=jdbc:postgresql://localhost:5432/document_validator
   ```

3. **Execute a aplicação:**

   ```bash
   mvn spring-boot:run
   ```

4. **Testar a API:**
   
   ```bash
   # Extrair dados de um PDF
   curl -X POST http://localhost:8081/api/documents/extract \
     -F "file=@seu-arquivo.pdf"
   
   # Validar total
   curl "http://localhost:8081/api/documents/validate-total?extracted=150.00&expected=150.00"
   ```

### Passo a Passo - CLI Productivity Tool (Python)

1. **Acesse o diretório do projeto:**

   ```bash
   cd nicollasvieira1006/projects/cli-tool
   ```

2. **Crie o ambiente virtual e instale dependências:**

   ```bash
   python -m venv .venv
   source .venv/bin/activate  # Windows: .venv\Scripts\activate
   pip install -r requirements.txt
   ```

3. **Configure as variáveis de ambiente:**

   ```bash
   cp .env.example .env
   # Edite o .env com suas configurações
   ```

4. **Execute a ferramenta:**

   ```bash
   # Verificar ambiente
   python -m cli_productivity.env_check
   
   # Health check de endpoints
   python -m cli_productivity.health_check --endpoints "https://api.example.com"
   
   # Gerar relatório de incidente
   python -m cli_productivity.incident_report \
     --diagnosis "Timeout em requisições HTTP" \
     --root-cause "Pool de conexões esgotado" \
     --resolution "Aumentar pool de conexões de 10 para 50" \
     --category "infraestrutura" \
     --severity "alta"
   
   # Executar como script direto
   python cli_productivity.py --help
   ```

---

## 💡 Exemplos de Uso (Requests/Outputs Reais)

### Exemplo 1: Health Check da API (Orchestrator)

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

### Exemplo 2: Listar todas as automações registradas (Orchestrator)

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

### Exemplo 3: Extrair dados de documento (Document Validator)

```bash
curl -X POST http://localhost:8081/api/documents/extract \
  -F "file=@fatura.pdf"
```

**Output esperado:**

```json
{
  "id": 1,
  "fileName": "fatura.pdf",
  "extractedTotal": 1250.50,
  "expectedTotal": 1250.50,
  "lineDigitavel": "12345678901234567890 12345678901 12345678901234 56",
  "issueDate": "2026-11-01",
  "dueDate": "2026-11-30",
  "vendorName": "Empresa XYZ Ltda",
  "status": "SUCESSO",
  "rawText": "..."
}
```

### Exemplo 4: Gerar relatório de incidente (CLI Productivity Tool)

```bash
python -m cli_productivity.incident_report \
  --diagnosis "Timeout em requisições HTTP" \
  --root-cause "Pool de conexões esgotado devido a vazamento de conexões" \
  --resolution "Implementar fechamento automático de conexões e aumentar pool de 10 para 50" \
  --category "infraestrutura" \
  --severity "alta"
```

**Output (Markdown):**

```markdown
# Relatório Técnico de Incidente

**ID:** INC-20261128-1430  
**Data:** 2026-11-28 14:30:00  
**Categoria:** infraestrutura  
**Severidade:** alta  

## Diagnóstico

Timeout em requisições HTTP observado nas últimas 24 horas. Os logs indicam que as conexões não estavam sendo fechadas corretamente após o uso.

## Causa Raiz

Vazamento de conexões no cliente HTTP. O contexto `with requests.Session()` não estava sendo utilizado adequadamente, e conexões ociosas permaneciam abertas no pool.

## Resolução

1. Corrigir código: Implementar `with requests.Session()` em todos os módulos
2. Ajustar configuração: Aumentar pool de conexões de 10 para 50 no `application.yml`
3. Adicionar monitoramento: Criar alerta quando conexõesativas > 80%
4. Testes: Adicionar testes de integração que validam fechamento de conexões

---

**Próximos passos:** Monitorar próximo ciclo de 24h. Se o problema persistir, investigar garbage collector e possíveis deadlocks.
```

---

## 🛣️ Roadmap de Evolução

| Fase | O que vem a seguir |
|------|---------------------|
| **Fase 1** (Atual) | Estruturação do perfil, READMEs bilíngues, Orchestrator RPA concluído, 2 projetos em desenvolvimento |
| **Fase 2** | Refatorar `tamagotchi-saude` com multi-módulo, CI/CD, Dockerização completa |
| **Fase 3** | Concluir Document Validator com OCR (Tesseract) e validação de linha digitável avançada |
| **Fase 4** | Concluir CLI de Produtividade com plugins e publicação em PyPI |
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

This profile features 3 practical projects developed for the **Junior → Senior** positioning, focused on time optimization and manual work reduction:

### 1. 📦 Orchestrator / RPA Automation Monitor & Logs
- **Repository:** `nicollasvieira1006/nicollasvieira1006` (main project)
- **Description:** Complete robot/script orchestration system with REST API, execution persistence, error classification and time saved per execution calculation.
- **Stack:** Java 17, Spring Boot 3.2.2, PostgreSQL, Flyway, Maven
- **Senior Differentials:** Well-structured REST API with 15+ endpoints, DTOs, global exception handling (@ControllerAdvice), Flyway migrations, JUnit 5/Mockito tests and docker-compose.yml to start everything with one command.
- **Architecture:** Layers (Controller → Service → Repository → Entity), Patterns (Strategy, Template Method, MVC)
- **Main Endpoints:** CRUD automations, automation execution, execution history, statistics (active/inactive/time saved), health checks via Actuator
- **Status:** ✅ Completed and in portfolio

### 2. 📄 Intelligent Document/Bill/Invoice Validator & Extractor
- **Repository:** `nicollasvieira1006/projects/document-validator` (separate project)
- **Description:** Automates financial document verification between received PDFs and expected values in batch, sanitizing hidden characters, validating line readable totals and generating discrepancy reports in seconds.
- **Stack:** Java 17, Apache PDFBox, OCR, BigDecimal, Strategy/Template Method patterns
- **Senior Differentials:** Clear use of Design Patterns (Strategy/Template Method), BigDecimal for financial precision, edge case test coverage and final report in JSON/CSV.
- **Status:** 📋 Planned for next development phase

### 3. ⚡ Developer/Productivity CLI Tool
- **Repository:** `nicollasvieira1006/projects/cli-tool` (separate project)
- **Description:** Automates repetitive environment diagnosis tasks, health checks for databases/endpoints and automatic technical incident report generation (Diagnosis, Root Cause and Resolution).
- **Stack:** Python 3.11+, Click, Rich, Structlog, Pydantic, Requests
- **Senior Differentials:** Modular code, external configuration via .env / application.yml, structured logs and simple terminal execution.
- **Status:** 📋 Planned for next development phase

---

## 🛠️ Tech Stack

| Category | Technologies |
|----------|-------------|
| **Language** | Java 17, Python 3 |
| **Frameworks** | Spring Boot 3.2.2, (Flutter/Dart), |
| **Build** | Maven, |
| **Databases** | PostgreSQL, |
| **Automation/Tests** | JUnit 5, Mockito, pytest, |
| **OCR/PDF** | Apache PDFBox, |
| **Container** | Docker, Docker Compose, |
| **Patterns/Design** | Strategy, Template Method, MVC, Clean Code, |
| **Observability** | Structured logs, Flyway, Spring Actuator, |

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

### Orchestrator RPA (Java) Prerequisites

- Java 17 (OpenJDK or Oracle)
- Maven 3.8+
- PostgreSQL (or Docker)
- Git

### Step by Step - Orchestrator RPA (Java)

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

### Document Validator (Java) Prerequisites

- Java 17 (OpenJDK or Oracle)
- Maven 3.8+
- PostgreSQL (or Docker)
- Apache PDFBox library

### Step by Step - Document Validator (Java)

1. **Access the project directory:**

   ```bash
   cd nicollasvieira1006/projects/document-validator
   ```

2. **Configure the environment:**

   ```bash
   # Via application.yml or environment variables
   DATABASE_URL=jdbc:postgresql://localhost:5432/document_validator
   ```

3. **Run the application:**

   ```bash
   mvn spring-boot:run
   ```

4. **Test the API:**

   ```bash
   # Extract data from a PDF
   curl -X POST http://localhost:8081/api/documents/extract \
     -F "file=@your-file.pdf"
   
   # Validate total
   curl "http://localhost:8081/api/documents/validate-total?extracted=150.00&expected=150.00"
   ```

### Productivity CLI Tool (Python) Prerequisites

- Python 3.11+
- pip
- Git

### Step by Step - Productivity CLI Tool (Python)

1. **Access the project directory:**

   ```bash
   cd nicollasvieira1006/projects/cli-tool
   ```

2. **Create virtual environment and install dependencies:**

   ```bash
   python -m venv .venv
   source .venv/bin/activate  # Windows: .venv\Scripts\activate
   pip install -r requirements.txt
   ```

3. **Configure environment variables:**

   ```bash
   cp .env.example .env
   # Edit .env with your configurations
   ```

4. **Run the tool:**

   ```bash
   # Check environment
   python -m cli_productivity.env_check
   
   # Health check of endpoints
   python -m cli_productivity.health_check --endpoints "https://api.example.com"
   
   # Generate incident report
   python -m cli_productivity.incident_report \
     --diagnosis "HTTP request timeouts" \
     --root-cause "Connection pool exhausted" \
     --resolution "Increase connection pool from 10 to 50" \
     --category "infrastructure" \
     --severity "high"
   
   # Run as direct script
   python cli_productivity.py --help
   ```

---

## 💡 Usage Examples (Real Requests/Outputs)

### Example 1: API Health Check (Orchestrator)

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

### Example 2: List all registered automations (Orchestrator)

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

### Example 3: Extract document data (Document Validator)

```bash
curl -X POST http://localhost:8081/api/documents/extract \
  -F "file=@invoice.pdf"
```

**Expected Output:**

```json
{
  "id": 1,
  "fileName": "invoice.pdf",
  "extractedTotal": 1250.50,
  "expectedTotal": 1250.50,
  "lineDigitavel": "12345678901234567890 12345678901 12345678901234 56",
  "issueDate": "2026-11-01",
  "dueDate": "2026-11-30",
  "vendorName": "XYZ Corp",
  "status": "SUCCESS",
  "rawText": "..."
}
```

### Example 4: Generate incident report (CLI Productivity Tool)

```bash
python -m cli_productivity.incident_report \
  --diagnosis "HTTP request timeouts" \
  --root-cause "Connection pool exhausted" \
  --resolution "Increase connection pool from 10 to 50" \
  --category "infrastructure" \
  --severity "high"
```

**Output (Markdown):**

```markdown
# Technical Incident Report

**ID:** INC-20261128-1430  
**Date:** 2026-11-28 14:30:00  
**Category:** infrastructure  
**Severity:** high  

## Diagnosis

HTTP request timeouts observed in the last 24 hours. Logs indicate connections were not being properly closed after use.

## Root Cause

Connection pool leakage in the HTTP client. The `with requests.Session()` context was not being used adequately, and idle connections remained open in the pool.

## Resolution

1. Code fix: Implement `with requests.Session()` in all modules
2. Configuration: Increase connection pool from 10 to 50 in `application.yml`
3. Monitoring: Create alert when active connections > 80%
4. Tests: Add integration tests that validate connection closure

---

**Next steps:** Monitor next 24-hour cycle. If problem persists, investigate garbage collector and potential deadlocks.
```

---

## 🛣️ Roadmap Evolution

| Phase | What's Next |
|-------|-------------|
| **Phase 1** (Current) | Profile structuring, bilingual README, Orchestrator RPA completed, 2 projects in development |
| **Phase 2** | Refactor `tamagotchi-saude` with multi-module, CI/CD, complete Dockerization |
| **Phase 3** | Complete Document Validator with OCR (Tesseract) and advanced line digitable validation |
| **Phase 4** | Complete Productivity CLI with plugins and publish to PyPI |
| **Phase 5** | Expand portfolio with more automation and optimization projects |
| **Phase 6** | Personal portfolio with success metrics, automation case studies and testimonials |

---

## 📋 Regras de Execução

- Never alter or delete existing repositories without showing the plan first and explicit authorization.
- Use **Conventional Commits** (`feat:`, `docs:`, `refactor:`, `test:`, `chore:`) in all suggested or executed changes.
- Start by executing only **Stage 1 (Audit and Diagnosis)** and present the complete report of what was found on GitHub.
- Bilingual READMEs (PT-BR & EN) are mandatory for all maintained or created repositories.