package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.SeguimientoEntregaDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.SeguimientoEntregaService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/seguimientoentrega")
public class SeguimientoEntregaRestController extends GenericoRestController<SeguimientoEntregaDTO> {

    private final SeguimientoEntregaService servicio;

    public SeguimientoEntregaRestController(SeguimientoEntregaService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<SeguimientoEntregaDTO> getServicio() {
        return servicio;
    }

}
