package pe.com.pukaraladrillos.service;

import java.util.List;
import pe.com.pukaraladrillos.dto.PedidoDTO;
import pe.com.pukaraladrillos.service.generic.GenericoService;

public interface PedidoService extends GenericoService<PedidoDTO> {
    List<Object[]> findCabeceraDetalle(Long id);

    List<Object[]> findDetallePedido(Long id);

    Long setCode();
}