package com.propai.backend.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI propAiOpenAPI() {
        return new OpenAPI()
                .components(new Components())
                .info(new Info()
                        .title("PropAI Backend API")
                        .description("API documentation for PropAI backend")
                        .version("v1.0.0")
                );
    }
}
