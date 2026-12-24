package com.academicplatform.api.configs;

// Importação de bibliotecas e componentes

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    
    // Configuração principal de segurança

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // Integra as configurações de CORS
            .cors(Customizer.withDefaults())

            // Desabilita CSRF para autenticação 
            .csrf(csrf -> csrf.disable())

            // Define a aplicação com Stateless
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            // Define as permissões das rotas 
            .authorizeHttpRequests(auth -> auth
                
                // Rotas públicas de autenticação 
                .requestMatchers(
                    "/swagger-ui.html",
                    "/swagger-ui/**",
                    "/v3/api-docs/**"
                ). permitAll()

                // Documentação Swagger
                .requestMatchers(
                    "/swagger-ui/**",
                    "/v3/api-docs"
                ).permitAll()

                // Demais rotas exigem autenticação
                .anyRequest().authenticated()
            )

            // Desabilita autenticação por formulário 
            .formLogin(form -> form.disable())

            // Dasabilita autenticação HTTP Basic
            .httpBasic(basic -> basic.disable());

        return http.build();
    }

    // Gerenciador de autenticação

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    // Criptografia de senhas com BCrypt

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}