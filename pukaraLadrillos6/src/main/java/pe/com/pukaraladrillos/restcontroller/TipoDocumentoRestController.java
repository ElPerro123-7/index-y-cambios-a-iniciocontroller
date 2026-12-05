package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.TipoDocumentoDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.TipoDocumentoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/tipodocumento")
public class TipoDocumentoRestController extends GenericoRestController<TipoDocumentoDTO> {

    private final TipoDocumentoService servicio;

    public TipoDocumentoRestController(TipoDocumentoService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<TipoDocumentoDTO> getServicio() {
        return servicio;
    }

}
