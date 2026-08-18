package com.tcs.plts.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Value("${frontend.url:http://localhost:4200}")
    private String frontendUrl;

    @Bean
    public OpenAPI pltsOpenAPI() {
        final String securitySchemeName = "bearerAuth";
        
        return new OpenAPI()
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName,
                                new SecurityScheme()
                                        .name(securitySchemeName)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("JWT authentication using Bearer token. Include the token in the Authorization header with format: 'Bearer {token}'")
                        )
                )
                .info(new Info()
                        .title("PLTS Backend API")
                        .description("Product Lifecycle Traceability System - REST API Documentation")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("PLTS Team")
                                .email("support@plts.com")
                        )
                        .license(new License()
                                .name("Enterprise License")
                                .url("https://plts.com/license")
                        )
                )
                .servers(List.of(
                        new Server().url("http://localhost:8085").description("Local Development"),
                        new Server().url(frontendUrl).description("Production Frontend")
                ));
    }
}
