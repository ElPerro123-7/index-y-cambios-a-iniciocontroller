package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pe.com.pukaraladrillos.entity.SeguimientoEntregaEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface SeguimientoEntregaRepository extends GenericoRepository<SeguimientoEntregaEntity, Long> {

    @Query("select s from SeguimientoEntregaEntity s where s.estado = true")
    List<SeguimientoEntregaEntity> findAllCustom();

    @Query("select s from SeguimientoEntregaEntity s where s.estado = true")
    Page<SeguimientoEntregaEntity> findAllCustom(Pageable pageable);

    @Query("select s from SeguimientoEntregaEntity s where s.pedido.codigo = :nroped order by s.fechaEvento desc")
    List<SeguimientoEntregaEntity> findByPedidoCodigo(@Param("nroped") Long nroped);
}
