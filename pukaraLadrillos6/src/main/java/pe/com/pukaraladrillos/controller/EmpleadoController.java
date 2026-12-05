package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.DistritoDTO;
import pe.com.pukaraladrillos.dto.EmpleadoDTO;
import pe.com.pukaraladrillos.dto.EstadoCivilDTO;
import pe.com.pukaraladrillos.dto.RolDTO;
import pe.com.pukaraladrillos.dto.SexoDTO;
import pe.com.pukaraladrillos.dto.TipoDocumentoDTO;
import pe.com.pukaraladrillos.service.DistritoService;
import pe.com.pukaraladrillos.service.EmpleadoService;
import pe.com.pukaraladrillos.service.EstadoCivilService;
import pe.com.pukaraladrillos.service.RolService;
import pe.com.pukaraladrillos.service.SexoService;
import pe.com.pukaraladrillos.service.TipoDocumentoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;
import pe.com.pukaraladrillos.util.GenerarEncriptacion;

@Controller
@RequestMapping("/empleado")
public class EmpleadoController extends GenericoController<EmpleadoDTO> {

    private final EmpleadoService servicio;
    private final DistritoService servicioDis;
    private final SexoService servicioSex;
    private final RolService servicioRol;
    private final EstadoCivilService servicioEsc;
    private final TipoDocumentoService servicioTipD;

    public EmpleadoController(
            EmpleadoService servicio,
            DistritoService servicioDis,
            SexoService servicioSex,
            RolService servicioRol,
            TipoDocumentoService servicioTipD,
            EstadoCivilService servicioEsc) {
        this.servicio = servicio;
        this.servicioDis = servicioDis;
        this.servicioSex = servicioSex;
        this.servicioRol = servicioRol;
        this.servicioTipD = servicioTipD;
        this.servicioEsc = servicioEsc;
    }

    @Override protected GenericoService<EmpleadoDTO> getServicio() { return servicio; }
    @Override protected String getRuta() { return "empleado"; }
    @Override protected String getVistaListar() { return "empleado/listarempleado"; }
    @Override protected String getVistaRegistrar() { return "empleado/registrarempleado"; }
    @Override protected String getVistaActualizar() { return "empleado/actualizarempleado"; }
    @Override protected String getVistaHabilitar() { return "empleado/habilitarempleado"; }
    @Override protected String getNombreLista() { return "listaempleado"; }
    @Override protected String getNombreObjeto() { return "empleado"; }

    @Override
    protected EmpleadoDTO crearObjeto() {
    	
        EmpleadoDTO empleado = new EmpleadoDTO();
        
        empleado.setClave(GenerarEncriptacion.encriptar(empleado.getClave()));
        empleado.setDistrito(new DistritoDTO());
        empleado.setSexo(new SexoDTO());
        empleado.setRol(new RolDTO());
        empleado.setTipodocumento(new TipoDocumentoDTO());
        empleado.setEstadocivil(new EstadoCivilDTO());
        empleado.setEstado(true);
        return empleado;
    }

    @Override
    protected void cargarCombos(Model modelo) {
    	modelo.addAttribute("listatipodocumento", servicioTipD.findAllCustom());
    	modelo.addAttribute("listadistrito", servicioDis.findAllCustom());
    	modelo.addAttribute("listasexo", servicioSex.findAllCustom());
    	modelo.addAttribute("listaestadocivil", servicioEsc.findAllCustom());
    	modelo.addAttribute("listarol", servicioRol.findAllCustom());
    	
    	
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("empleado") EmpleadoDTO obj) {
        servicio.add(obj);
        return "redirect:/empleado/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("empleado") EmpleadoDTO obj, @PathVariable Long id) {
        obj.setCodigo(id);
        servicio.update(obj, id);
        return "redirect:/empleado/listar";
    }
}
