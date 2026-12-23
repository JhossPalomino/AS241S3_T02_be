package pe.edu.vallegrande.SantaRita.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import pe.edu.vallegrande.SantaRita.dto.WorkerRequest;
import pe.edu.vallegrande.SantaRita.jwt.JwtUtil;
import pe.edu.vallegrande.SantaRita.model.Rol;
import pe.edu.vallegrande.SantaRita.model.User;
import pe.edu.vallegrande.SantaRita.model.Worker;
import pe.edu.vallegrande.SantaRita.repository.RolRepository;
import pe.edu.vallegrande.SantaRita.repository.UserRepository;
import pe.edu.vallegrande.SantaRita.repository.WorkerRepository;

@Slf4j
@Service
public class AuthServiceImpl {
    
    @Autowired
    private WorkerRepository workerRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 🔥 NUEVO - necesario para autenticar correctamente
    @Autowired
    private AuthenticationManager authenticationManager;


    public List<Worker> findAll() {
        log.info("Listando Datos: ");
        return workerRepository.findAll();
    }
    
    public Worker save(WorkerRequest request) {
        User user = userRepository.findById(request.getId_user())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Rol rol = rolRepository.findById(request.getId_rol())
            .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        Worker worker = new Worker();
        worker.setNombreUsuario(request.getUsername());
        log.info("Password recibido: " + request.getPassword());
        worker.setContraseña(passwordEncoder.encode(request.getPassword()));
        worker.setUser(user);
        worker.setRol(rol);

        return workerRepository.save(worker);
    }

  public String login(String username, String password) {

    log.info("Intentando login: {}", username);

    // Buscar usuario
    Worker worker = workerRepository.findByNombreUsuario(username)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    // Validar contraseña usando bcrypt
    if (!passwordEncoder.matches(password, worker.getContraseña())) {
        log.warn("Contraseña incorrecta para usuario {}", username);
        throw new RuntimeException("Contraseña incorrecta");
    }

    // Generar token con rol
    String role = "ROLE_" + worker.getRol().getNombre().toUpperCase();

    return jwtUtil.generateToken(username, role);
}
}
