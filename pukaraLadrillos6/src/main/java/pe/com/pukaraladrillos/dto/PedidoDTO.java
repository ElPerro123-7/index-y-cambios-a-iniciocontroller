package pe.com.pukaraladrillos.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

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
public class PedidoDTO extends BaseDTO {
    private LocalDateTime fecha;
    private LocalDate fechaEntrega;
    private String direccionEntrega;
    private String observacion;
    private Boolean estado;
    
    // FK
    private DistritoDTO distrito;
    private ClienteDTO cliente;
    private EmpleadoDTO empleado;
    
    // Adicionales
    private String empleadoNombreCompleto;
    private String clienteNombreCompleto;
    private double subtotal;
    private double igv;
    private double total;
    private List<DetallePedidoDTO> detalles;


    public String getEmpleadoNombreCompleto() { return empleadoNombreCompleto; }
    public void setEmpleadoNombreCompleto(String empleadoNombreCompleto) { this.empleadoNombreCompleto = empleadoNombreCompleto; }

    public String getClienteNombreCompleto() { return clienteNombreCompleto; }
    public void setClienteNombreCompleto(String clienteNombreCompleto) { this.clienteNombreCompleto = clienteNombreCompleto; }


    public double getSubtotal() { return subtotal; }
    public void setSubtotal(double subtotal) { this.subtotal = subtotal; }

    public double getIgv() { return igv; }
    public void setIgv(double igv) { this.igv = igv; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public List<DetallePedidoDTO> getDetalles() { return detalles; }
    public void setDetalles(List<DetallePedidoDTO> detalles) { this.detalles = detalles; }
}