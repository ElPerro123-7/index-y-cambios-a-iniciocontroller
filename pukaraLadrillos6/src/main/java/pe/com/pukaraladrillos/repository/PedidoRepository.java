package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pe.com.pukaraladrillos.entity.PedidoEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface PedidoRepository extends GenericoRepository<PedidoEntity, Long> {

    @Query("select p from PedidoEntity p where p.estado = true")
    List<PedidoEntity> findAllCustom();

    @Query("select p from PedidoEntity p where p.estado = true")
    Page<PedidoEntity> findAllCustom(Pageable pageable);

    @Query(value = "SELECT COALESCE(MAX(nroped), 0) + 1 FROM pedido", nativeQuery = true)
    Long setCode();

    // Cabecera del pedido: numero, fecha, fecha de entrega, empleado, cliente,
    // direccion y celular del cliente, direccion de entrega, distrito y estado
    @Query("""
            select p.codigo, p.fecha, p.fechaEntrega,
            CONCAT(e.nombre,' ',e.apellidopaterno,' ',e.apellidomaterno),
            CONCAT(c.nombre,' ',c.apellidopaterno,' ',c.apellidomaterno),
            c.direccion, c.celular,
            p.direccionEntrega, d.nombre,
            p.estado
            from PedidoEntity p
            inner join p.empleado e
            inner join p.cliente c
            inner join p.distrito d
            where p.codigo = :id
            """)
    List<Object[]> findCabeceraDetalle(@Param("id") Long id);

    // Detalle del pedido: producto, cantidad, precio e importe
    @Query("""
            select pr.nombre, d.cantidad, d.precio, (d.cantidad * d.precio)
            from DetallePedidoEntity d
            inner join d.producto pr
            where d.pedido.codigo = :id
            """)
    List<Object[]> findDetallePedido(@Param("id") Long id);
}
