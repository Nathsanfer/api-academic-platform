package com.academicplatform.api.configs;

// Importação das bibliotecas e componentes

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {

        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()

            // Informações gerais da API
            .info(new Info()
                .title("Academic Platform API")
                .version("1.0.0")
                .description("API REST para gerenciamento de uma plataforma acadêmica, com funcionalidade para alunos, professores e administradores.")
                .contact(new Contact()
                    .name("Equipe Academic Platform")
                )    
            )

            //Configuração de autenticação JWT
            .addSecurityItem(new SecurityRequirement()
                .addList(securitySchemeName)
            )

            .components(new Components()
                .addSecuritySchemes(
                    securitySchemeName,
                    new SecurityScheme()
                        .name(securitySchemeName)
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")
                )
            );
    }
}
