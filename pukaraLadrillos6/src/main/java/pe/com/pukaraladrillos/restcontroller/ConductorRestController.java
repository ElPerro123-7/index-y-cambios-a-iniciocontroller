package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.ConductorDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.ConductorService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/conductor")
public class ConductorRestController extends GenericoRestController<ConductorDTO> {

    private final ConductorService servicio;

    public ConductorRestController(ConductorService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<ConductorDTO> getServicio() {
        return servicio;
    }

}
