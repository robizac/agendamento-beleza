package br.com.postech.agendamentobeleza.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Classe de configuração do OpenAPI 3 (anteriormente conhecida como Swagger) para
 * documentação da API.
 * <p>
 * Esta configuração define metadados básicos como título, versão e descrição,
 * que serão exibidos na interface do Swagger UI.
 */
@Configuration
public class SwaggerConfig {

    /**
     * Define o bean de configuração da OpenAPI.
     *
     * @return Uma instância de {@link OpenAPI} contendo informações básicas sobre a API.
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Agendamento Beleza")
                        .version("1.0")
                        .description("Documentação dos endpoints da API de Agendamento de Serviços de Beleza"));
    }
}
