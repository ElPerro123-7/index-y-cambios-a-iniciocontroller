package pe.com.pukaraladrillos.service;

import java.util.List;

import pe.com.pukaraladrillos.dto.SeguimientoEntregaDTO;
import pe.com.pukaraladrillos.service.generic.GenericoService;

public interface SeguimientoEntregaService extends GenericoService<SeguimientoEntregaDTO> {
    //historial de un pedido, del evento mas reciente al mas antiguo
    List<SeguimientoEntregaDTO> findByPedidoCodigo(Long nroped);
}
