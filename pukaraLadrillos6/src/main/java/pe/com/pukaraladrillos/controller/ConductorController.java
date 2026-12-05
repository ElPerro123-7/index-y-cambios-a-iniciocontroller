package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.ConductorDTO;
import pe.com.pukaraladrillos.dto.TipoDocumentoDTO;
import pe.com.pukaraladrillos.service.ConductorService;
import pe.com.pukaraladrillos.service.TipoDocumentoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/conductor")
public class ConductorController extends GenericoController<ConductorDTO> {

    private final ConductorService servicio;
    private final TipoDocumentoService servicioTipD;

    public ConductorController(ConductorService servicio, TipoDocumentoService servicioTipD) {
        this.servicio = servicio;
        this.servicioTipD = servicioTipD;
    }

    @Override protected GenericoService<ConductorDTO> getServicio() { return servicio; }
    @Override protected String getRuta() { return "conductor"; }
    @Override protected String getVistaListar() { return "conductor/listarconductor"; }
    @Override protected String getVistaRegistrar() { return "conductor/registrarconductor"; }
    @Override protected String getVistaActualizar() { return "conductor/actualizarconductor"; }
    @Override protected String getVistaHabilitar() { return "conductor/habilitarconductor"; }
    @Override protected String getNombreLista() { return "listaconductor"; }
    @Override protected String getNombreObjeto() { return "conductor"; }

    @Override
    protected ConductorDTO crearObjeto() {
        ConductorDTO conductor = new ConductorDTO();
        conductor.setTipodocumento(new TipoDocumentoDTO());
        return conductor;
    }

    @Override
    protected void cargarCombos(Model modelo) {
        modelo.addAttribute("listatipodocumento", servicioTipD.findAllCustom());
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("conductor") ConductorDTO obj) {
        servicio.add(obj);
        return "redirect:/conductor/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("conductor") ConductorDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/conductor/listar";
    }
}