package com.example.koul_tounsi_springboot.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")              // toutes les routes qui commencent par /api
                .allowedOrigins("http://localhost:4200") // ton frontend Angular
                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS") // toutes les méthodes utiles
                .allowedHeaders("*")                 // tous headers acceptés (Content-Type, Authorization…)
                .exposedHeaders("Authorization")     // si tu utilises JWT, pour que le token soit lisible côté Angular
                .allowCredentials(true)              // autorise l’envoi des cookies
                .maxAge(3600);                       // cache la config CORS pour 1h
    }
}
