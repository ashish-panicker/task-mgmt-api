package org.example.taskmgmtapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskManagementOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Task Management API")
                        .description("REST API for managing tasks (Mini Jira)")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Ashish")
                                .email("ashish@example.com")
                                .url("https://example.com")
                        )
                );
    }
}