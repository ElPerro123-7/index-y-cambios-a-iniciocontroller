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
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import pe.com.pukaraladrillos.entity.base.BaseEntity;

@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@Entity(name = "ConductorEntity")
@Table(name = "conductor")
public class ConductorEntity extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "codcond")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;

    @Column(name = "apellidopaterno", length = 40, nullable = false)
    private String apellidopaterno;

    @Column(name = "apellidomaterno", length = 40, nullable = false)
    private String apellidomaterno;

    @Column(name = "numerodocumento", length = 15, nullable = false)
    private String numerodocumento;

    @Column(name = "licencia", length = 20, nullable = false)
    private String licencia;

    @Column(name = "categoria", length = 10, nullable = false)
    private String categoria;

    @Column(name = "celular", length = 15, nullable = false)
    private String celular;


    @ManyToOne
    @JoinColumn(name = "codtipd", nullable = false)
    private TipoDocumentoEntity tipodocumento;
}



