package pe.com.pukaraladrillos.dto;

import java.math.BigDecimal;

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
public class VehiculoDTO extends BaseDTO {

    private String placa;
    private String marca;
    private String modelo;
    private BigDecimal capacidadMillares;
    private Boolean estado;
}