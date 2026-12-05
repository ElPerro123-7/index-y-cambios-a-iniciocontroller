package pe.com.pukaraladrillos.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity(name = "SeguimientoEntregaEntity")
@Table(name = "seguimientoentrega")
public class SeguimientoEntregaEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idseg")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(name = "fecevento", nullable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime fechaEvento;

    @Column(name = "detalleevento", length = 250)
    private String detalleEvento;

    @Column(name = "estseg", nullable = false)
    private Boolean estado;

    // claves foraneas (todas NOT NULL en la BD)
    @ManyToOne
    @JoinColumn(name = "nroped", nullable = false)
    private PedidoEntity pedido;

    @ManyToOne
    @JoinColumn(name = "codestent", nullable = false)
    private EstadoEntregaEntity estadoEntrega;

    @ManyToOne
    @JoinColumn(name = "codcond", nullable = false)
    private ConductorEntity conductor;

    @ManyToOne
    @JoinColumn(name = "codveh", nullable = false)
    private VehiculoEntity vehiculo;
}
