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
                .securityMatcher("/**") // 🔥 Cadena PRINCIPAL del proyecto
                .csrf(csrf -> csrf.disable())
                .cors(cors -> {})

                .authorizeHttpRequests(auth -> auth
                    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                    // 🔥 Permitir login explícitamente
                    .requestMatchers("/auth/login").permitAll()
                    .requestMatchers("/auth/**").permitAll()

                    // Usuarios (si quieres proteger, cambia a roles)
                    .requestMatchers("/user/**").permitAll()

                    // Rutas protegidas con roles
                    .requestMatchers("/order/**").hasAnyRole("ADMIN","SUPERVISOR","CAJERO")
                    .requestMatchers("/purchase/**").hasAnyRole("ADMIN","SUPERVISOR","CAJERO")
                    .requestMatchers("/products/**").hasAnyRole("ADMIN","ALMACEN","CAJERO")
                    .requestMatchers("/category/**").hasAnyRole("ALMACEN","CAJERO","ADMIN")

                    // Swagger
                    .requestMatchers("swagger-ui/**").permitAll()

                    // Cualquier otra ruta requiere token
                    .anyRequest().authenticated()
                )

                // Sin sesiones
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // Filtro JWT
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)

                .build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
