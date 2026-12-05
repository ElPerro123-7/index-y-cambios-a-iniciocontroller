package pe.com.pukaraladrillos.dto;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import pe.com.pukaraladrillos.dto.base.BaseDTO;

@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
public class ClienteDTO extends BaseDTO {
    private String nombre;
    private String apellidopaterno;
    private String apellidomaterno;
    private String numerodocumento;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechanacimiento;

    private String nacionalidad;
    private String direccion;
    private String telefono;
    private String celular;
    private String correo;
    private Boolean estado;

    private DistritoDTO distrito;
    private SexoDTO sexo;
    private TipoDocumentoDTO tipodocumento;
}
