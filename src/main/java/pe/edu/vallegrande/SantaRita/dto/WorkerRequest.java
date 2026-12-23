package pe.edu.vallegrande.SantaRita.dto;

import lombok.Data;

@Data
public class WorkerRequest {
    private String username;
    private String password;
    private Long id_user;
    private Long id_rol;
}
