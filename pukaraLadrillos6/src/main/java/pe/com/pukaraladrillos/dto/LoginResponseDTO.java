package pe.com.pukaraladrillos.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDTO {
    private String token;
    @Builder.Default
    private String tipo = "Bearer";
    private Long codigo;
    private String usuario;
    private String nombrecompleto;
    private String rol;
}