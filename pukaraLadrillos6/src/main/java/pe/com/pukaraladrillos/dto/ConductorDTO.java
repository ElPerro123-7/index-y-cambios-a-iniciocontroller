package pe.com.pukaraladrillos.dto;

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
public class ConductorDTO extends BaseDTO {

    private String nombre;
    private String apellidopaterno;
    private String apellidomaterno;
    private String numerodocumento;
    private String licencia;
    private String categoria;
    private String celular;
    private Boolean estado;

    private TipoDocumentoDTO tipodocumento;
}