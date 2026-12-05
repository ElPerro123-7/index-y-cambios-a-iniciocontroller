package pe.com.pukaraladrillos.entity;

import java.io.Serializable;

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
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity(name = "DetallePedidoEntity")
@Table(name = "detallepedido")
public class DetallePedidoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "nrodetped")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(name = "canped", nullable = false)
    private Integer cantidad;

    @Column(name = "preped", nullable = false)
    private Double precio;

    // se excluye de toString/equals/hashCode para evitar recursion infinita
    // (PedidoEntity tambien tiene @Data y contiene la lista de detalles)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne
    @JoinColumn(name = "nroped", nullable = false)
    private PedidoEntity pedido;

    @ManyToOne
    @JoinColumn(name = "codpro", nullable = false)
    private ProductoLadrilloEntity producto;
}
