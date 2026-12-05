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
@EqualsAndHashCode(callSuper = false)
public class EstadoEntregaDTO extends BaseDTO {
    private String nombre;
    private String descripcion;
    private Boolean estado;
}
