package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.DistritoDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.DistritoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/distrito")
public class DistritoRestController extends GenericoRestController<DistritoDTO> {

    private final DistritoService servicio;

    public DistritoRestController(DistritoService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<DistritoDTO> getServicio() {
        return servicio;
    }
}
