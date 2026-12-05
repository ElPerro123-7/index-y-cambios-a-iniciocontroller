package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.RolDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.RolService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/rol")
public class RolRestController extends GenericoRestController<RolDTO> {

    private final RolService servicio;

    public RolRestController(RolService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<RolDTO> getServicio() {
        return servicio;
    }

}
