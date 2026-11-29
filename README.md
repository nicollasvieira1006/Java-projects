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

Olá, eu sou o **Nicollas Vieira**. Atualmente sou **Desenvolvedor Java RPA**, mas a minha jornada começou no **Suporte Técnico e Infraestrutura**.

**De onde vim:** Entrar na área de tecnologia partindo de Suporte Técnico e Infraestrutura foi o meu caminho. Tenho experiência em atendimento ao usuário, resolução de incidentes, gestão de redes e servidores. Fazer a transição para desenvolvimento de software focado em automação foi o próximo passo natural da minha carreira.

**O que eu faço:** Desenvolvo soluções em Java RPA, automatizando processos, integrações de sistemas e validação de documentos. Trabalho com Spring Boot, Selenium WebDriver, Playwright, e lido com extração/validação de documentos PDF/OCR, tratamento de exceções e observabilidade via logs.

**Objetivo atual:** Consolidar meu portfólio no nível **Desenvolvedor Júnior → Pleno**, demonstrando maturidade de arquitetura, código limpo, testes, boas práticas de Git (commits semânticos, PRs, branches) e foco real em **otimização de tempo e redução de trabalho manual**.

Não adianta ter código bonito se ele não resolve problema real. Por isso, todos os projetos do meu portfólio surgem para resolver situações que eu enfrentei no dia a dia - ou que vi colegas enfrentando. Não tem "To-Do List" nem "Calculadora" aqui: tem automação que salva tempo, validação que evita prejuízo e ferramentas que fazem o trabalho pesado ficar mais leve.

---

## 🚀 Projetos em Destaque

Este perfil apresenta 3 projetos práticos que desenvolvi para crescer do nível Júnior para Pleno, sempre focando em resolver problemas reais e economizar tempo:

### 1. 📦 Orchestrator / Monitor de Automações RPA & Logs
- **Repositório:** `nicollasvieira1006/nicollasvieira1006` (projeto principal)
- **Descrição:** Sistema completo de orquestração de robôs/scripts com API REST, persistência de execuções, classificação de erros e cálculo de tempo economizado por execução.
- **Stack:** Java 17, Spring Boot 3.2.2, PostgreSQL, Flyway, Maven
- **Diferenciais que eu mais gosto:** API REST bem estruturada com diversos endpoints, DTOs, tratamento global de exceções (@ControllerAdvice), migrations com Flyway e testes unitários com JUnit 5/Mockito. O legal é poder subir tudo com um único `docker-compose up`.
- **Arquitetura:** Camadas (Controller → Service → Repository → Entity), Patterns (Strategy, Template Method, MVC)
- **Endpoints principais:** CRUD de automações, execução de scripts, histórico de execuções, estatísticas (átivas/inativas/tempo economizado), health checks via Actuator
- **Status:** ✅ Concluído e já uso na prática

### 2. 📄 Validador e Extrator Inteligente de Documentos/Boletos/Faturas
- **Repositório:** `nicollasvieira1006/projects/document-validator` (projeto separado)
- **Descrição:** Automatiza a conferência financeira entre documentos PDF recebidos e valores esperados em lote, sanitizando caracteres ocultos, validando linha digitável/totais e gerando relatório de divergências em segundos.
- **Stack:** Java 17, Apache PDFBox, BigDecimal, Strategy/Template Method Patterns
- **Diferenciais:** Uso claro de Design Patterns (Strategy/Template Method), BigDecimal para precisão financeira (nunca mais erre centavos!), cobertura de testes para casos de borda e relatório final em JSON/CSV.
- **Status:** 📋 Em desenvolvimento - ainda estou aprimorando a parte de OCR e validação de linha digitável

### 3. ⚡ CLI / Ferramenta de Produtividade para Desenvolvedores ou Suporte N2/N3
- **Repositório:** `nicollasvieira1006/projects/cli-tool` (projeto separado)
- **Descrição:** Automatiza tarefas repetitivas de diagnóstico de ambiente, verificação de saúde de endpoints/bancos de dados e geração automática de relatórios técnicos de incidentes (Diagnóstico, Causa Raiz e Resolução).
- **Stack:** Python 3.11+, Click, Rich, Structlog, Pydantic, Requests
- **Diferenciais:** Código modular, configuração externa via .env/application.yml, logs estruturados e execução simples via terminal. Criei para não ter mais que digitar os mesmos comandos de diagnóstico toda vez que um incidente acontece.
- **Status:** 📋 Em desenvolvimento - ainda vou adicionar mais comandos e deixar pronto para publicar no PyPI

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
- ✅ Portfolio bilíngue (PT-BR & EN) para recrutadores internacionais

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

3. **Roda a aplicação com Maven:**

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

3. **Roda a aplicação:**

   ```bash
   mvn spring-boot:run
   ```

4. **Testa a API:**

   ```bash
   # Extrai dados do PDF
   curl -X POST http://localhost:8081/api/documents/extract \
     -F "file=@seu-arquivo.pdf"
   
   # Valida total
   curl "http://localhost:8081/api/documents/validate-total?extracted=150.00&expected=150.00"
   ```

### Passo a Passo - CLI Productivity Tool (Python)

1. **Acesse o diretório do projeto:**

   ```bash
   cd nicollasvieira1006/projects/cli-tool
   ```

2. **Crie o ambiente virtual e instala as dependências:**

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

4. **Roda a ferramenta:**

   ```bash
   # Verifica o ambiente
   python -m cli_productivity.env_check
   
   # Health check de endpoints
   python -m cli_productivity.health_check --endpoints "https://api.example.com"
   
   # Gera relatório de incidente
   python -m cli_productivity.incident_report \
     --diagnosis "Timeout em requisições HTTP" \
     --root-cause "Pool de conexões esgotado" \
     --resolution "Aumentar pool de conexões de 10 para 50" \
     --category "infraestrutura" \
     --severidade "alta"
   
   # Executa como script direto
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
  --severidade "alta"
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
| **Fase 1** (Atual) | Estruturação do perfil, READMEs bilíngue, Orchestrator RPA concluído, 2 projetos em desenvolvimento |
| **Fase 2** | Refatorar `tamagotchi-saude` com multi-módulo, CI/CD, Dockerização completa |
| **Fase 3** | Concluir Document Validator com OCR (Tesseract) e validação de linha digitável avançada |
| **Fase 4** | Concluir CLI de Produtividade com plugins e publicação em PyPI |
| **Fase 5** | Expandir portfolio com mais projetos de automação e otimização |
| **Fase 6** | Portfolio pessoal com casos de sucesso, métricas de automação e depoimentos |

---

## 📋 Regras de Execução

- Nunca altere ou delete repositórios existentes sem mostrar o plano antes e pedir autorização explícita.
- Use **Conventional Commits** (`feat:`, `docs:`, `refactor:`, `test:`, `chore:`) em todas as alterações sugeridas ou executadas.
- Comece agora executando apenas a **Etapa 1 (Auditoria e Diagnóstico)** e apresente o relatório completo do que encontrou no GitHub.
- READMEs bilíngues (PT-BR & EN) são obrigatórios para todos os repositórios mantidos ou criados.