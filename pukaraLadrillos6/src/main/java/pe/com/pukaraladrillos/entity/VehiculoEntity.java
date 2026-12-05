package pe.com.pukaraladrillos.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity(name = "VehiculoEntity")
@Table(name = "vehiculo")
public class VehiculoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "codveh")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(name = "placa", length = 15, nullable = false, unique = true)
    private String placa;

    @Column(name = "marca", length = 40, nullable = false)
    private String marca;

    @Column(name = "modelo", length = 40)
    private String modelo;

    @Column(name = "capacidad_millares", precision = 10, scale = 2, nullable = false)
    private BigDecimal capacidadMillares;

    @Builder.Default
    @Column(name = "estado", nullable = false)
    private Boolean estado = true;
}
