package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.EstadoEntregaDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.EstadoEntregaService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/estadoentrega")
public class EstadoEntregaRestController extends GenericoRestController<EstadoEntregaDTO> {

    private final EstadoEntregaService servicio;

    public EstadoEntregaRestController(EstadoEntregaService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<EstadoEntregaDTO> getServicio() {
        return servicio;
    }

}
