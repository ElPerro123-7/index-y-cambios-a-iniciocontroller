package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.DistritoDTO;
import pe.com.pukaraladrillos.service.DistritoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/distrito")
public class DistritoController extends GenericoController<DistritoDTO> {

    private final DistritoService servicio;

    public DistritoController(DistritoService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<DistritoDTO> getServicio() {
        return servicio;
    }

    @Override
    protected String getRuta() {
        return "distrito";
    }

    @Override
    protected String getVistaListar() {
        return "distrito/listardistrito";
    }

    @Override
    protected String getVistaRegistrar() {
        return "distrito/registrardistrito";
    }

    @Override
    protected String getVistaActualizar() {
        return "distrito/actualizardistrito";
    }

    @Override
    protected String getVistaHabilitar() {
        return "distrito/habilitardistrito";
    }

    @Override
    protected String getNombreLista() {
        return "listadistrito";
    }

    @Override
    protected String getNombreObjeto() {
        return "distrito";
    }

    @Override
    protected DistritoDTO crearObjeto() {
        return new DistritoDTO();
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("distrito") DistritoDTO obj) {
        servicio.add(obj);
        return "redirect:/distrito/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("distrito") DistritoDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/distrito/listar";
    }
}
