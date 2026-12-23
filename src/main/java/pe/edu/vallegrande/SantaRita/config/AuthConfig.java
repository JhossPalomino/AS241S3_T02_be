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
                
                // Habilitar CORS (Angular)
                .cors(cors -> {}) 

                .authorizeHttpRequests(auth -> auth
                    // 1. Permitir todas las solicitudes OPTIONS (CORS Pre-flight) sin autenticación
                    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll() 

                    // 2. Rutas de autenticación
                    .requestMatchers("/auth/**").permitAll()

                    // 3. Usuarios con roles específicos
                    .requestMatchers("/user/**").hasAnyRole("ADMIN","SUPERVISOR","CAJERO") 

                    // 4. Ordenes:
                    //    - GET /order/list/** permitido a cualquiera autenticado
                    //    - POST /order/save y PUT /order/update/** solo roles válidos
                    .requestMatchers(HttpMethod.GET, "/order/list/**").authenticated()
                    .requestMatchers(HttpMethod.POST, "/order/save").hasAnyRole("ADMIN","SUPERVISOR","CAJERO")
                    .requestMatchers(HttpMethod.PUT, "/order/update/**").hasAnyRole("ADMIN","SUPERVISOR","CAJERO")
                    .requestMatchers(HttpMethod.PUT, "/order/state/**").hasAnyRole("ADMIN","SUPERVISOR","CAJERO")
                    .requestMatchers("/purchase/**").hasAnyRole("ADMIN","SUPERVISOR","CAJERO")
                    .requestMatchers("/products/**").hasAnyRole("ADMIN","ALMACEN","CAJERO")
                    .requestMatchers("/category/**").hasAnyRole("ALMACEN","CAJERO","ADMIN")
                    .requestMatchers("/supplier/**").hasAnyRole("ALMACEN","CAJERO","ADMIN")
                    
                    // 5. Swagger
                    .requestMatchers("swagger-ui/**").permitAll()
                    
                    // 6. Cualquier otra petición debe estar autenticada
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
