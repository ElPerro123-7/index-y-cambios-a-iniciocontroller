package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.TipoDocumentoDTO;
import pe.com.pukaraladrillos.service.TipoDocumentoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/tipodocumento")
public class TipoDocumentoController extends GenericoController<TipoDocumentoDTO> {

    private final TipoDocumentoService servicio;

    public TipoDocumentoController(TipoDocumentoService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<TipoDocumentoDTO> getServicio() {
        return servicio;
    }

    @Override
    protected String getRuta() {
        return "tipodocumento";
    }

    @Override
    protected String getVistaListar() {
        return "tipodocumento/listartipodocumento";
    }

    @Override
    protected String getVistaRegistrar() {
        return "tipodocumento/registrartipodocumento";
    }

    @Override
    protected String getVistaActualizar() {
        return "tipodocumento/actualizartipodocumento";
    }

    @Override
    protected String getVistaHabilitar() {
        return "tipodocumento/habilitartipodocumento";
    }

    @Override
    protected String getNombreLista() {
        return "listatipodocumento";
    }

    @Override
    protected String getNombreObjeto() {
        return "tipodocumento";
    }

    @Override
    protected TipoDocumentoDTO crearObjeto() {
        return new TipoDocumentoDTO();
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("tipodocumento") TipoDocumentoDTO obj) {
        servicio.add(obj);
        return "redirect:/tipodocumento/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("tipodocumento") TipoDocumentoDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/tipodocumento/listar";
    }
}
