package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pe.com.pukaraladrillos.entity.DetallePedidoEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface DetallePedidoRepository extends GenericoRepository<DetallePedidoEntity, Long> {

    @Query("select d from DetallePedidoEntity d where d.pedido.codigo = :nroped")
    List<DetallePedidoEntity> findByPedidoCodigo(@Param("nroped") Long nroped);
}
