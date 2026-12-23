package pe.edu.vallegrande.SantaRita.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkerReponse {
    private String username;
    private String role;
}
