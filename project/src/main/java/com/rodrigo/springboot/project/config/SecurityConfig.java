package com.rodrigo.springboot.project.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.rodrigo.springboot.project.filter.JwtAuthFilter;

/*
 * Configuración principal de seguridad.
 * Define las reglas de acceso a los endpoint y configura el filtro JWT
 * Permite acceso sin autenticación a /auth/public y /auth/login.
 * Protege los demás:
 * - /api/users/**
 * - /api/policies/**
 * - /private
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationProvider authProvider, JwtAuthFilter jwtAuthFilter) throws Exception {
        http
            //JWT no usa sesiones -> CSRF off
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
            //Endopoints públicos
                .requestMatchers("/auth/login", "/auth/public").permitAll()
                .requestMatchers(HttpMethod.OPTIONS).permitAll() //permitir HTTP OPTIONS para no tener errores de CORS.
                // Documentación Swagger si lo quieres público
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
                //USER puede hacer solo GET a usuarios y pólizas
                .requestMatchers(HttpMethod.GET, "/api/users/**").hasAnyRole("USER","ADMIN")
                .requestMatchers(HttpMethod.GET, "/api/policies/**").hasAnyRole("USER","ADMIN")
                //ADMIN es el único que puede modificar los datos (POST, PUT y DELETE)
                .requestMatchers(HttpMethod.POST, "/api/users/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/users/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/users/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/policies/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/policies/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/policies/**").hasRole("ADMIN")
                //Cualquier otra cosa requiera autenticación
                .anyRequest().authenticated()
            )
            //Sesssion Stateless (requerido para JWT)
            .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            //Establecemos custom authentication provider
            .authenticationProvider(authProvider)
            //Añadimos nuestro filtro JWT antes que el de Spring Security (filtro por defecto)
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

         return http.build();
    }

    /*
     * Encriptación BCrypt (para almacenar passwords) 
    */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    /*
     * Bean AuthenticationManager. Requerido para autenticación programática y necesario para el AuthController (login)
    */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

}
