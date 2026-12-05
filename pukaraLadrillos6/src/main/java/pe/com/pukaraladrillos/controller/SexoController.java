package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.SexoDTO;
import pe.com.pukaraladrillos.service.SexoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/sexo")
public class SexoController extends GenericoController<SexoDTO> {

    private final SexoService servicio;

    public SexoController(SexoService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<SexoDTO> getServicio() {
        return servicio;
    }

    @Override
    protected String getRuta() {
        return "sexo";
    }

    @Override
    protected String getVistaListar() {
        return "sexo/listarsexo";
    }

    @Override
    protected String getVistaRegistrar() {
        return "sexo/registrarsexo";
    }

    @Override
    protected String getVistaActualizar() {
        return "sexo/actualizarsexo";
    }

    @Override
    protected String getVistaHabilitar() {
        return "sexo/habilitarsexo";
    }

    @Override
    protected String getNombreLista() {
        return "listasexo";
    }

    @Override
    protected String getNombreObjeto() {
        return "sexo";
    }

    @Override
    protected SexoDTO crearObjeto() {
        return new SexoDTO();
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("sexo") SexoDTO obj) {
        servicio.add(obj);
        return "redirect:/sexo/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("sexo") SexoDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/sexo/listar";
    }
}
