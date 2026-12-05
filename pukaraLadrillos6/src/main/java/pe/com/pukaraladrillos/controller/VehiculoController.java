package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.VehiculoDTO;
import pe.com.pukaraladrillos.service.VehiculoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/vehiculo")
public class VehiculoController extends GenericoController<VehiculoDTO> {

    private final VehiculoService servicio;

    public VehiculoController(VehiculoService servicio) {
        this.servicio = servicio;
    }

    @Override protected GenericoService<VehiculoDTO> getServicio() { return servicio; }
    @Override protected String getRuta() { return "vehiculo"; }
    @Override protected String getVistaListar() { return "vehiculo/listarvehiculo"; }
    @Override protected String getVistaRegistrar() { return "vehiculo/registrarvehiculo"; }
    @Override protected String getVistaActualizar() { return "vehiculo/actualizarvehiculo"; }
    @Override protected String getVistaHabilitar() { return "vehiculo/habilitarvehiculo"; }
    @Override protected String getNombreLista() { return "listavehiculo"; }
    @Override protected String getNombreObjeto() { return "vehiculo"; }

    @Override
    protected VehiculoDTO crearObjeto() {
        return new VehiculoDTO();
    }

    @Override
    protected void cargarCombos(Model modelo) {
        // Add dropdown lists here if vehiculo has foreign keys (e.g., tipovehiculo)
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("vehiculo") VehiculoDTO obj) {
        servicio.add(obj);
        return "redirect:/vehiculo/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("vehiculo") VehiculoDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/vehiculo/listar";
    }
}