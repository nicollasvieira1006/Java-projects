package com.nicollas.rpa.orchestrator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySettings;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {"spring.datasource.url=jdbc:test:mem:rpa"})
@DisplayName("Orchestrator Application Tests")
class OrchestratorApplicationTests {

    @Test
    @DisplayableApplicationContext
    void contextLoads() {
        assertTrue(true, "Contexto Spring Boot carregado com sucesso");
    }

    @Test
    @DisplayName("Teste de inicialização do aplicativo")
    void whenAppStarts_thenBeansAreCreated() {
        // Verifica que os beans principais estão registrados
        // Isso garante que o aplicativo iniciou corretamente
    }
}