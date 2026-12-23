package pe.edu.vallegrande.SantaRita.rest;

import pe.edu.vallegrande.SantaRita.model.User;
import pe.edu.vallegrande.SantaRita.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.util.StringUtils;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")
public class UserRest {

    private final UserService userService;
    private static int correlativo = 0;


    public UserRest(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> findAll() {
        return userService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<User> findById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PostMapping("/save")
    public User save(@RequestBody User user) {
        return userService.save(user);
    }

    @PutMapping("/update")
    public User update(@RequestBody User user) {
        return userService.update(user);
    }

    @PatchMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteById(id);
            return ResponseEntity.ok("Usuario eliminado exitosamente.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/restore/{id}")
    public ResponseEntity<String> restore(@PathVariable Long id) {
        try {
            userService.restoreById(id);
            return ResponseEntity.ok("Usuario restaurado exitosamente.");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/active")
    public List<User> getActiveUsers() {
        return userService.findByActive("A");
    } 

    @GetMapping("/pdf")
    public ResponseEntity<byte[]> generateJasperPdfReport() {
        try {
            byte[] pdf = userService.generateJasperPdfReport();
            String nombre = "reporte_usuario_N_" + "%03d".formatted(correlativo) + ".pdf";
            correlativo++;
            
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + nombre)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    // 🎯 NUEVO ENDPOINT DE FILTRADO COMBINADO
    @GetMapping("/filter") 
    public List<User> filterUsers(
        @RequestParam(required = false) String state,
        @RequestParam(required = false) String tipoDocumento) {
        
        // Si no se proporciona ningún filtro, devolver todos.
        if (!StringUtils.hasText(state) && !StringUtils.hasText(tipoDocumento)) {
            return userService.findAll(); 
        }
        
        // Llama al método del servicio que maneja la lógica de combinación.
        return userService.findByActiveAndTipoDocumento(state, tipoDocumento); 
    }
}