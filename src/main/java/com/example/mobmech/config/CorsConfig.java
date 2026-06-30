package com.example.mobmech.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of(
                "http://localhost:5173",
                "http://127.0.0.1:5173",
<<<<<<< HEAD

        "https://mobmech-frontend.vercel.app",
        "https://mob-mech-frontend.vercel.app",
        "https://mobmech-frontend-jyuc32s82-albin646s-projects.vercel.app"
=======
                "https://mobmech-frontend.vercel.app",
                "https://mobmech-frontend-jyuc32s82-albin646s-projects.vercel.app"
>>>>>>> 07090ee (Allow Vercel frontend in CORS)
        ));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}