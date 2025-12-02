package com.example.Loanify.configs;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI myCustomConfig(){
        return new OpenAPI().info(

                        // Adding title and subtitle to the swagger doc :
                        new Info()
                                .title("Loanify")
                                .description("Loan Management System by Eshwari Chavan")
                )

                .servers(List.of(new io.swagger.v3.oas.models.servers.Server()
                                .url("http://localhost:8080").description("local"),
                        new Server()
                                .url("http://localhost:8081").description("live")));


    }
}
