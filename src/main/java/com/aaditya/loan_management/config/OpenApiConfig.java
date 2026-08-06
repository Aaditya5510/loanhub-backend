package com.aaditya.loan_management.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI loanHubOpenAPI() {

        final String securitySchemeName = "Bearer Authentication";

        return new OpenAPI()
                .info(
                        new Info()
                                .title("LoanHub API")
                                .version("v1.0")
                                .description("""
                                        LoanHub is a backend application that helps users manage multiple loans from different banks in one place.
                                        
                                        Key Features:
                                        • JWT-based Authentication
                                        • Loan Management
                                        • Automatic EMI Schedule Generation
                                        • Payment Tracking
                                        • Dashboard Analytics
                                        • Financial Insights
                                        
                                        Tech Stack:
                                        Java 21, Spring Boot, Spring Security, Hibernate, Spring Data JPA, MySQL, JWT, Docker
                                        
                                        Deployment:
                                        Railway
                                        
                                        Version:
                                        v1.0
                                        """)
                                .contact(
                                        new Contact()
                                                .name("Aaditya Kumar Singh")
                                                .email("aadityakumarsingh224@gmail.com")
                                )
                                .license(
                                        new License()
                                                .name("Personal Project")
                                )
                )

                .addSecurityItem(
                        new SecurityRequirement()
                                .addList(securitySchemeName)
                )

                .components(
                        new Components()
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