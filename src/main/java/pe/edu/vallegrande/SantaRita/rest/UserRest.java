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
        userService.deleteById(id);
        return ResponseEntity.ok("Usuario eliminado exitosamente.");
    }

    @PatchMapping("/restore/{id}")
    public ResponseEntity<String> restore(@PathVariable Long id) {
        userService.restoreById(id);
        return ResponseEntity.ok("Usuario restaurado exitosamente.");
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
                    //Renombrar el archivo PDF al descargar
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + nombre)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdf);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

@GetMapping("/filterByState")
public List<User> findByActiveState(@RequestParam(required = false) String state) {
    if (state == null || state.isEmpty()) {
        return userService.findAll(); // Devuelve todos si no hay filtro
    }
    return userService.findByActive(state); // Devuelve filtrados por estado
}

@SuppressWarnings("null")
@GetMapping("/filterByStateAndTipo")
public List<User> findByStateAndTipo(
        @RequestParam(required = false) String state,
        @RequestParam(required = false) String tipo) {

    if ((state == null || state.isEmpty()) && (tipo == null || tipo.isEmpty())) {
        return userService.findAll();
    }

    if ((state != null && !state.isEmpty()) && (tipo == null || tipo.isEmpty())) {
        return userService.findByActive(state);
    }

    if ((tipo != null && !tipo.isEmpty()) && (state == null || state.isEmpty())) {
        return userService.findByTipo(tipo.charAt(0));
    }

    return userService.findByStateAndTipo(state, tipo.charAt(0));
}

}
