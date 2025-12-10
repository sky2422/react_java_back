package com.example.board.config;

import io.swagger.v3.oas.models.*;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.*;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI springOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Board API")
                        .description("CRUD 게시판 API 명세서")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("sky")
                                .email("tkrhddbf@gmail.com"))
                        .license(new License().name("Apache 2.0"))
                )
                .externalDocs(new ExternalDocumentation()
                        .description("추가 문서")
                        .url("https://example.com/docs"));
    }
}
