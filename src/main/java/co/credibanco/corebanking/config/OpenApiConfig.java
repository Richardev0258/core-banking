package co.credibanco.corebanking.config;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI coreBankingOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Core Banking API")
                        .version("1.0.0")
                        .description("API para administración de tarjetas y transacciones")
                        .contact(new Contact().name("Equipo Tech").email("tech@credibanco.co")));
    }
}