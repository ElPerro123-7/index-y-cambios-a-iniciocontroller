package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.EstadoCivilDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.EstadoCivilService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/estadocivil")
public class EstadoCivilRestController extends GenericoRestController<EstadoCivilDTO> {

    private final EstadoCivilService servicio;

    public EstadoCivilRestController(EstadoCivilService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<EstadoCivilDTO> getServicio() {
        return servicio;
    }

}
