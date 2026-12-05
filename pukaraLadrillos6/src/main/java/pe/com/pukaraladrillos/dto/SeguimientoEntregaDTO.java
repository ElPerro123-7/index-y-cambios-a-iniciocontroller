package pe.com.pukaraladrillos.dto;

import java.time.LocalDateTime;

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
@EqualsAndHashCode(callSuper = false)
public class SeguimientoEntregaDTO extends BaseDTO {
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime fechaEvento;
    private String detalleEvento;
    private Boolean estado;

    // claves foraneas
    private PedidoDTO pedido;
    private EstadoEntregaDTO estadoEntrega;
    private ConductorDTO conductor;
    private VehiculoDTO vehiculo;
}
