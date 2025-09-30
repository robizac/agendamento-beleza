package br.com.postech.agendamentobeleza.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Classe de testes unitários para {@link SwaggerConfig}.
 * <p>
 * Garante que a configuração do bean {@code OpenAPI} está correta,
 * verificando o título, a versão e a descrição da documentação.
 */
@DisplayName("Testes para a classe de configuração do Swagger/OpenAPI")
class SwaggerConfigTest {

    private final SwaggerConfig swaggerConfig = new SwaggerConfig();

    /**
     * Testa se o método customOpenAPI retorna uma instância válida de OpenAPI
     * com as informações de título, versão e descrição corretas.
     */
    @Test
    @DisplayName("Deve retornar um objeto OpenAPI configurado corretamente")
    void customOpenAPI_DeveRetornarOpenAPIConfigurado() {
        // Ação
        OpenAPI openAPI = swaggerConfig.customOpenAPI();

        // Asserts
        assertNotNull(openAPI, "O objeto OpenAPI não deve ser nulo.");

        Info info = openAPI.getInfo();
        assertNotNull(info, "O objeto Info não deve ser nulo.");

        // Verifica os valores exatos da configuração
        assertEquals("API Agendamento Beleza", info.getTitle(), "O título da API deve estar correto.");
        assertEquals("1.0", info.getVersion(), "A versão da API deve estar correta.");
        assertEquals("Documentação dos endpoints da API de Agendamento de Serviços de Beleza", info.getDescription(), "A descrição da API deve estar correta.");
    }
}
