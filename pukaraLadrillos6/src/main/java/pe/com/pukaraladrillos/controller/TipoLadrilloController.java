package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.TipoLadrilloDTO;
import pe.com.pukaraladrillos.service.TipoLadrilloService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/tipoladrillo")
public class TipoLadrilloController extends GenericoController<TipoLadrilloDTO> {

    private final TipoLadrilloService servicio;

    public TipoLadrilloController(TipoLadrilloService servicio) {
        this.servicio = servicio;
    }

    @Override protected GenericoService<TipoLadrilloDTO> getServicio() { return servicio; }
    @Override protected String getRuta() { return "tipoladrillo"; }
    @Override protected String getVistaListar() { return "tipoladrillo/listartipoladrillo"; }
    @Override protected String getVistaRegistrar() { return "tipoladrillo/registrartipoladrillo"; }
    @Override protected String getVistaActualizar() { return "tipoladrillo/actualizartipoladrillo"; }
    @Override protected String getVistaHabilitar() { return "tipoladrillo/habilitartipoladrillo"; }
    @Override protected String getNombreLista() { return "listatipoladrillo"; }
    @Override protected String getNombreObjeto() { return "tipoladrillo"; }

    @Override
    protected TipoLadrilloDTO crearObjeto() {
        return new TipoLadrilloDTO();
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("tipoladrillo") TipoLadrilloDTO obj) {
        servicio.add(obj);
        return "redirect:/tipoladrillo/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("tipoladrillo") TipoLadrilloDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/tipoladrillo/listar";
    }
}
