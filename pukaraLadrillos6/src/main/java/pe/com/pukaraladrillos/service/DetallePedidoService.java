package pe.com.pukaraladrillos.service;

import java.util.List;

import pe.com.pukaraladrillos.dto.DetallePedidoDTO;

// El detalle se registra, actualiza y anula junto con su pedido (PedidoService),
// igual que DetalleTicketPedido en CiberElectrik. Aqui solo se consulta.
public interface DetallePedidoService {
    List<DetallePedidoDTO> findByPedidoCodigo(Long nroped);
}
