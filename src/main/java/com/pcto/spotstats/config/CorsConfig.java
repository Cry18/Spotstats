package com.pcto.spotstats.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configurazione CORS (Cross-Origin Resource Sharing).
 *
 * Senza questa configurazione, il browser blocca le chiamate
 * dal Frontend (es. porta 3000) al Backend (porta 8080).
 * Con questa configurazione, accettiamo richieste da qualsiasi origine.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")         // tutti gli endpoint
                .allowedOrigins("*")       // qualsiasi origine (FE su qualsiasi porta)
                .allowedMethods("GET", "POST", "OPTIONS");
    }
}
