package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.EstadoEntregaDTO;
import pe.com.pukaraladrillos.service.EstadoEntregaService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/estadoentrega")
public class EstadoEntregaController extends GenericoController<EstadoEntregaDTO> {

    private final EstadoEntregaService servicio;

    public EstadoEntregaController(EstadoEntregaService servicio) {
        this.servicio = servicio;
    }

    @Override protected GenericoService<EstadoEntregaDTO> getServicio() { return servicio; }
    @Override protected String getRuta() { return "estadoentrega"; }
    @Override protected String getVistaListar() { return "estadoentrega/listarestadoentrega"; }
    @Override protected String getVistaRegistrar() { return "estadoentrega/registrarestadoentrega"; }
    @Override protected String getVistaActualizar() { return "estadoentrega/actualizarestadoentrega"; }
    @Override protected String getVistaHabilitar() { return "estadoentrega/habilitarestadoentrega"; }
    @Override protected String getNombreLista() { return "listaestadoentrega"; }
    @Override protected String getNombreObjeto() { return "estadoentrega"; }

    @Override
    protected EstadoEntregaDTO crearObjeto() {
        return new EstadoEntregaDTO();
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("estadoentrega") EstadoEntregaDTO obj) {
        servicio.add(obj);
        return "redirect:/estadoentrega/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("estadoentrega") EstadoEntregaDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/estadoentrega/listar";
    }
}
