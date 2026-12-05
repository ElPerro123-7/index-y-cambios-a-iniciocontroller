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
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity(name = "ProductoLadrilloEntity")
@Table(name = "productoladrillo")
public class ProductoLadrilloEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "codpro")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(name = "nompro", length = 80, nullable = false)
    private String nombre;

    @Column(name = "despro", length = 250, nullable = false)
    private String descripcion;

    @Column(name = "prepro", nullable = false)
    private Double precio;

    @Column(name = "canpro", nullable = false)
    private Integer stock;

    @Column(name = "estpro", nullable = false)
    private Boolean estado;

    // claves foraneas
    @ManyToOne
    @JoinColumn(name = "codtipolad", nullable = false)
    private TipoLadrilloEntity tipoladrillo;

    @ManyToOne
    @JoinColumn(name = "codunimed", nullable = false)
    private UnidadMedidaEntity unidadmedida;
}
