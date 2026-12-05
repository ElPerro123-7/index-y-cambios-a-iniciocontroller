package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.SexoDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.SexoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/sexo")
public class SexoRestController extends GenericoRestController<SexoDTO> {

    private final SexoService servicio;

    public SexoRestController(SexoService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<SexoDTO> getServicio() {
        return servicio;
    }

}
