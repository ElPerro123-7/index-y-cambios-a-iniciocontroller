package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.ClienteDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.ClienteService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/cliente")
public class ClienteRestController extends GenericoRestController<ClienteDTO> {

    private final ClienteService servicio;

    public ClienteRestController(ClienteService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<ClienteDTO> getServicio() {
        return servicio;
    }

}
