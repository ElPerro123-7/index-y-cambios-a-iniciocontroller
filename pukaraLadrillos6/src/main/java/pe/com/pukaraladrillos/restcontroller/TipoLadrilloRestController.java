package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.TipoLadrilloDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.TipoLadrilloService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/tipoladrillo")
public class TipoLadrilloRestController extends GenericoRestController<TipoLadrilloDTO> {

    private final TipoLadrilloService servicio;

    public TipoLadrilloRestController(TipoLadrilloService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<TipoLadrilloDTO> getServicio() {
        return servicio;
    }
}
