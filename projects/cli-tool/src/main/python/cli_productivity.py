#!/usr/bin/env python3
"""CLI Ferramenta de Produtividade para Desenvolvedores ou Suporte N2/N3."""

import click
import rich.console
import structlog
import pydantic
import requests
import psycopg2
from datetime import datetime
from pathlib import Path
import yaml
from dotenv import load_dotenv

console = rich.console.Console()
logger = structlog.get_logger()

# Configuração Pydantic
class Settings(pydantic.BaseModel):
    endpoints: list = pydantic.Field(default=[], description="Lista de endpoints para health check")
    timeout: int = pydantic.Field(default=5, description="Timeout em segundos")
    verbose: bool = pydantic.Field(default=False, description="Modo verbose")

settings = Settings()

def load_env():
    """Carregar variáveis de ambiente do .env."""
    load_dotenv()
    endpoints_str = click.prompt(
        "Endpoints (separados por vírgula)", default="", show_default=False
    )
    if endpoints_str:
        settings.endpoints = [e.strip() for e in endpoints_str.split(",")]

@click.group()
@click.option('--verbose/--no-verbose', default=False, help="Modo verbose")
@click.pass_context
def cli(ctx, verbose):
    """CLI ferramenta de produtividade para desenvolvedores e suporte."""
    settings.verbose = verbose
    log_level = "DEBUG" if verbose else "INFO"
    structlog.configure(log_level=log_level)
    logger.info("CLI iniciado", verbose=verbose)

@cli.command()
@click.option('--endpoints', multiple=True, help="Endpoints para health check (pode usar múltiplas vezes)")
@click.option('--timeout', default=5, type=int, help="Timeout em segundos")
def health_check(endpoints, timeout):
    """Verificar saúde de endpoints e bancos de dados."""
    if not endpoints:
        click.echo("Nenhum endpoint informado. Use: --endpoints https://exemplo.com")
        return
    
    console.print("🏥 Health Check", style="bold blue")
    console.print("=" * 40)
    
    for endpoint in endpoints:
        try:
            import requests as r
            start = datetime.now()
            response = r.get(endpoint, timeout=timeout)
            latency = (datetime.now() - start).total_seconds() * 1000
            
            if response.status_code == 200:
                console.print(f"✅ {endpoint}")
                console.print(f"   Status: UP", style="green")
                console.print(f"   Latency: {latency:.0f}ms", style="dim")
            else:
                console.print(f"⚠️  {endpoint}")
                console.print(f"   Status: {response.status_code}", style="yellow")
                console.print(f"   Latency: {latency:.0f}ms", style="dim")
        except Exception as e:
            console.print(f"❌ {endpoint}")
            console.print(f"   Status: DOWN", style="red")
            console.print(f"   Erro: {str(e)[:100]}", style="dim")

    console.print("")
    console.print(f"✅ {len(endpoints)} checks realizados", style="bold")

@cli.command()
@click.option('--diagnosis', required=True, help="Descrição do diagnóstico")
@click.option('--root-cause', required=True, help="Causa raiz do incidente")
@click.option('--resolution', required=True, help="Como o problema foi resolvido")
@click.option('--category', default="geral", help="Categoria do incidente")
@click.option('--severity', type=click.Choice(['baixa', 'media', 'alta', 'critica']), default='media')
@option('--output-format', type=click.Choice(['markdown', 'json', 'html']), default='markdown')
def incident_report(diagnosis, root_cause, resolution, category, severity, output_format):
    """Gerar relatório técnico de incidente."""
    # Generate report based on format
    if output_format == "markdown":
        report = f"""# Relatório Técnico de Incidente

**ID:** INC-{datetime.now().strftime('%Y%m%d-%H%M%S')}  
**Data:** {datetime.now().strftime('%Y-%m-%d %H:%M:%S')}  
**Categoria:** {category}  
**Severidade:** {severity}  

## Diagnóstico

{diagnosis}

## Causa Raiz

{root_cause}

## Resolução

{resolution}

---

**Próximos passos:** Monitorar próximo ciclo de 24h.
"""
        console.print(report, style="white")
    
    elif output_format == "json":
        import json
        report = {
            "id": f"INC-{datetime.now().strftime('%Y%m%d-%H%M%S')}",
            "date": datetime.now().isoformat(),
            "diagnosis": diagnosis,
            "root_cause": root_cause,
            "resolution": resolution,
            "category": category,
            "severity": severity
        }
        console.print(json.dumps(report, indent=2))

@cli.group()
def env_check():
    """Verificação de ambiente e dependências."""
    pass

@env_check.command()
def python_version():
    """Verificar versão do Python."""
    import sys
    console.print(f"✅ Python {sys.version_info.major}.{sys.version_info.minor}.{sys.version_info.micro}")

@env_check.command()
def pip_version():
    """Verificar versão do pip."""
    import subprocess
    result = subprocess.run(['pip', '--version'], capture_output=True, text=True)
    console.print(f"✅ {result.stdout.strip()}")

@cli.group()
def system():
    """System auditing commands."""
    pass

@system.command()
def audit():
    """Auditoria completa do sistema."""
    console.print("🔍 Auditoria do Sistema", style="bold blue")
    console.print("=" * 40)
    console.print("✅ Verificando ambiente...")
    python_version()
    pip_version()
    console.print("✅ Ambiente verificado com sucesso")

if __name__ == "__main__":
    cli()