package pe.edu.vallegrande.SantaRita.rest;

import pe.edu.vallegrande.SantaRita.dto.AuthRequest;
import pe.edu.vallegrande.SantaRita.dto.WorkerReponse;
import pe.edu.vallegrande.SantaRita.dto.WorkerRequest;

import pe.edu.vallegrande.SantaRita.model.Worker;

import pe.edu.vallegrande.SantaRita.service.impl.AuthServiceImpl;

import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import lombok.Data;

@RestController
@RequestMapping("/auth")
public class AuthRest {

    @Autowired
    private AuthServiceImpl authServiceImpl;

    @GetMapping("/me")
    public ResponseEntity<WorkerReponse> getCurrentUserInfo(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Worker worker = authServiceImpl.findbyusername(username);
        if (worker == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        String role = worker.getRol().getNombre();
        return ResponseEntity.ok(new WorkerReponse(username, role));
    }

    @PostMapping("/save")
    public Worker save(@RequestBody WorkerRequest request) {
        return authServiceImpl.save(request);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        String token = authServiceImpl.login(request.getUsername(), request.getPassword());
        return ResponseEntity.ok(new JwtResponse(token));
    }

     @GetMapping("/debug")
    public Map<String, Object> debug() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return Map.of(
            "username", auth.getName(),
            "authorities", auth.getAuthorities()
        );
    }

    @Data
    static class JwtResponse {
        private final String token;
    }
}


@Data
 class JwtResponse {
    private final String token;
}