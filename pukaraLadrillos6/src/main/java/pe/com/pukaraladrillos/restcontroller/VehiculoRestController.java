package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.VehiculoDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.VehiculoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/vehiculo")
public class VehiculoRestController extends GenericoRestController<VehiculoDTO> {

    private final VehiculoService servicio;

    public VehiculoRestController(VehiculoService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<VehiculoDTO> getServicio() {
        return servicio;
    }

}
