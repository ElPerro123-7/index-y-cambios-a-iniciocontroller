package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.UnidadMedidaDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.UnidadMedidaService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/unidadmedida")
public class UnidadMedidaRestController extends GenericoRestController<UnidadMedidaDTO> {

    private final UnidadMedidaService servicio;

    public UnidadMedidaRestController(UnidadMedidaService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<UnidadMedidaDTO> getServicio() {
        return servicio;
    }

}
