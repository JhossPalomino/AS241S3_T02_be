package pe.edu.vallegrande.SantaRita.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod; 
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import pe.edu.vallegrande.SantaRita.jwt.JwtFilter;

@Configuration
public class AuthConfig {
    
    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http 
                .csrf(csrf -> csrf.disable())
                
                // HABILITAR CORS (necesario para el front de Angular)
                .cors(cors -> {}) 

                .authorizeHttpRequests(auth -> auth
                    // 1. Permite todas las solicitudes OPTIONS (CORS Pre-flight) sin autenticación
                    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll() 
                    .requestMatchers("/**").permitAll()
                    
                    // 2. Rutas de autenticación
                    .requestMatchers("/auth/**").permitAll()
                    
                    // 3. Permite la lectura (GET) de usuarios (listar) SIN autenticación.
                    // Esto arregla la carga inicial si el token falla.
                    //.requestMatchers(HttpMethod.GET, "/user/**").permitAll() 
                    
                    // 4. Las rutas de /user/ que no son GET (POST, PUT, PATCH) SÍ requieren roles.
                    // Esto protege las acciones de guardar, actualizar, eliminar y restaurar.
                    .requestMatchers("/user/**").hasAnyRole("ADMIN","SUPERVISOR","CAJERO") 
                    
                    // Otras rutas con roles
                    .requestMatchers("/order/**").hasAnyRole("ADMIN","SUPERVISOR","CAJERO")
                    .requestMatchers("/purchase/**").hasAnyRole("ADMIN","SUPERVISOR","CAJERO")
                    //.requestMatchers("/products/**").hasAnyRole("ADMIN","ALMACEN","CAJERO")
                    .requestMatchers("/products/**").permitAll()
                    .requestMatchers("/category/**").hasAnyRole("ALMACEN","CAJERO","ADMIN")
                    
                    // Permite acceso a Swagger
                    .requestMatchers(
                        "swagger-ui/**"
                    ).permitAll()
                    
                    // 5. Cualquier otra petición debe estar autenticada
                    .anyRequest().authenticated()
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}