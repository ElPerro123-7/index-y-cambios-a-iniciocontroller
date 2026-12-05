package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.EstadoCivilDTO;
import pe.com.pukaraladrillos.service.EstadoCivilService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/estadocivil")
public class EstadoCivilController extends GenericoController<EstadoCivilDTO> {

    private final EstadoCivilService servicio;

    public EstadoCivilController(EstadoCivilService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<EstadoCivilDTO> getServicio() {
        return servicio;
    }

    @Override
    protected String getRuta() {
        return "estadocivil";
    }

    @Override
    protected String getVistaListar() {
        return "estadocivil/listarestadocivil";
    }

    @Override
    protected String getVistaRegistrar() {
        return "estadocivil/registrarestadocivil";
    }

    @Override
    protected String getVistaActualizar() {
        return "estadocivil/actualizarestadocivil";
    }

    @Override
    protected String getVistaHabilitar() {
        return "estadocivil/habilitarestadocivil";
    }

    @Override
    protected String getNombreLista() {
        return "listaestadocivil";
    }

    @Override
    protected String getNombreObjeto() {
        return "estadocivil";
    }

    @Override
    protected EstadoCivilDTO crearObjeto() {
        return new EstadoCivilDTO();
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("estadocivil") EstadoCivilDTO obj) {
        servicio.add(obj);
        return "redirect:/estadocivil/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("estadocivil") EstadoCivilDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/estadocivil/listar";
    }
}
