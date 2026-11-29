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

Hi, I'm **Nicollas Vieira**. I'm currently a **Java RPA Developer**, but my journey started in **Technical Support and Infrastructure**.

**Where I came from:** Getting into tech from Technical Support and Infrastructure was my path. I have experience in user support, incident management, network and server administration. Making the transition to software development focused on automation was the natural next step in my career.

**What I do:** I develop Java RPA solutions, automating processes, system integrations and document validation. I work with Spring Boot, Selenium WebDriver, Playwright, and handle PDF/OCR document extraction/validation, exception handling and observability via logs.

**Current Goal:** Consolidate my portfolio at the **Junior → Senior** level, demonstrating architecture maturity, clean code, testing, Git best practices (semantic commits, PRs, branches) and focus on **time optimization and manual work reduction**.

I don't believe in pretty code if it doesn't solve real problems. That's why all the projects in my portfolio were born to solve actual problems I've faced - or saw my colleagues face. No "To-Do List" or "Calculator" here: there's automation that saves time, validation that prevents losses, and tools that make heavy work lighter.

---

## 🚀 Highlighted Projects

This profile features 3 practical projects I developed to grow from Junior to Senior level, always focusing on solving real problems and saving time:

### 1. 📦 Orchestrator / RPA Automation Monitor & Logs
- **Repository:** `nicollasvieira1006/nicollasvieira1006` (main project)
- **Description:** Complete robot/script orchestration system with REST API, execution persistence, error classification and time saved per execution calculation.
- **Stack:** Java 17, Spring Boot 3.2.2, PostgreSQL, Flyway, Maven
- **Senior Differentials:** Well-structured REST API with numerous endpoints, DTOs, global exception handling (@ControllerAdvice), Flyway migrations, JUnit 5/Mockito tests and docker-compose.yml to start everything with one command.
- **Architecture:** Layers (Controller → Service → Repository → Entity), Patterns (Strategy, Template Method, MVC)
- **Main Endpoints:** CRUD automations, automation execution, execution history, statistics (active/inactive/time saved), health checks via Actuator
- **Status:** ✅ Completed and in use

### 2. 📄 Intelligent Document/Bill/Invoice Validator & Extractor
- **Repository:** `nicollasvieira1006/projects/document-validator` (separate project)
- **Description:** Automates financial document verification between received PDFs and expected values in batch, sanitizing hidden characters, validating line readable totals and generating discrepancy reports in seconds.
- **Stack:** Java 17, Apache PDFBox, OCR, BigDecimal, Strategy/Template Method patterns
- **Senior Differentials:** Clear use of Design Patterns (Strategy/Template Method), BigDecimal for financial precision (no more cents errors!), edge case test coverage and final report in JSON/CSV.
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

## 📋 Execution Rules

- Never alter or delete existing repositories without showing the plan first and explicit authorization.
- Use **Conventional Commits** (`feat:`, `docs:`, `refactor:`, `test:`, `chore:`) in all suggested or executed changes.
- Start by executing only **Stage 1 (Audit and Diagnosis)** and present the complete report of what was found on GitHub.
- Bilingual READMEs (PT-BR & EN) are mandatory for all maintained or created repositories.