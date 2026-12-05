package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.RolDTO;
import pe.com.pukaraladrillos.service.RolService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/rol")
public class RolController extends GenericoController<RolDTO> {

    private final RolService servicio;

    public RolController(RolService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<RolDTO> getServicio() {
        return servicio;
    }

    @Override
    protected String getRuta() {
        return "rol";
    }

    @Override
    protected String getVistaListar() {
        return "rol/listarrol";
    }

    @Override
    protected String getVistaRegistrar() {
        return "rol/registrarrol";
    }

    @Override
    protected String getVistaActualizar() {
        return "rol/actualizarrol";
    }

    @Override
    protected String getVistaHabilitar() {
        return "rol/habilitarrol";
    }

    @Override
    protected String getNombreLista() {
        return "listarrol";
    }

    @Override
    protected String getNombreObjeto() {
        return "rol";
    }

    @Override
    protected RolDTO crearObjeto() {
        return new RolDTO();
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("rol") RolDTO obj) {
        servicio.add(obj);
        return "redirect:/rol/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("rol") RolDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/rol/listar";
    }
}
