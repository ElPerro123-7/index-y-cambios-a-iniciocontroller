package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.PedidoDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.PedidoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/pedido")
public class PedidoRestController extends GenericoRestController<PedidoDTO> {

    private final PedidoService servicio;

    public PedidoRestController(PedidoService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<PedidoDTO> getServicio() {
        return servicio;
    }
}
