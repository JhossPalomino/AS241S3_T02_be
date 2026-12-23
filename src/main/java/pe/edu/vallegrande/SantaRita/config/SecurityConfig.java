package pe.edu.vallegrande.SantaRita.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 🔥 Ya NO compite con la cadena principal
    @Bean(name = "legacyFilterChain")
    public SecurityFilterChain legacySecurityFilterChain(HttpSecurity http) throws Exception {
        return http
                .securityMatcher("/legacy/**") // ✔ solo afecta rutas legacy
                .build();
    }
}
