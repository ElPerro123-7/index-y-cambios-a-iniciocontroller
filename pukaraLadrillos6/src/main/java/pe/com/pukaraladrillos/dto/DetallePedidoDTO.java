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
public class DetallePedidoDTO extends BaseDTO {
    private ProductoLadrilloDTO producto;
    private int cantidad;
    private double precio;
    private double total;
}
