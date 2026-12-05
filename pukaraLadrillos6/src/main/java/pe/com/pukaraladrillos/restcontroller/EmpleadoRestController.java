package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.EmpleadoDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.EmpleadoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/empleado")
public class EmpleadoRestController extends GenericoRestController<EmpleadoDTO> {

    private final EmpleadoService servicio;

    public EmpleadoRestController(EmpleadoService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<EmpleadoDTO> getServicio() {
        return servicio;
    }

}
