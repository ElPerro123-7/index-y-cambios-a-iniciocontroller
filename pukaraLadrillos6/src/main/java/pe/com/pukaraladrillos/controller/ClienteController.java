package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.ClienteDTO;
import pe.com.pukaraladrillos.dto.DistritoDTO;
import pe.com.pukaraladrillos.dto.SexoDTO;
import pe.com.pukaraladrillos.dto.TipoDocumentoDTO;
import pe.com.pukaraladrillos.service.ClienteService;
import pe.com.pukaraladrillos.service.DistritoService;
import pe.com.pukaraladrillos.service.EstadoCivilService;
import pe.com.pukaraladrillos.service.SexoService;
import pe.com.pukaraladrillos.service.TipoDocumentoService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/cliente")
public class ClienteController extends GenericoController<ClienteDTO> {

    private final ClienteService servicio;
    private final DistritoService servicioDis;
    private final SexoService servicioSex;
    private final TipoDocumentoService servicioTipD;
    private final EstadoCivilService servicioEstC;

    public ClienteController(ClienteService servicio, DistritoService servicioDis,
            SexoService servicioSex, TipoDocumentoService servicioTipD,
            EstadoCivilService servicioEstC) {
        this.servicio = servicio;
        this.servicioDis = servicioDis;
        this.servicioSex = servicioSex;
        this.servicioTipD = servicioTipD;
        this.servicioEstC = servicioEstC;
    }

    @Override
    protected GenericoService<ClienteDTO> getServicio() {
        return servicio;
    }

    @Override
    protected String getRuta() {
        return "cliente";
    }

    @Override
    protected String getVistaListar() {
        return "cliente/listarcliente";
    }

    @Override
    protected String getVistaRegistrar() {
        return "cliente/registrarcliente";
    }

    @Override
    protected String getVistaActualizar() {
        return "cliente/actualizarcliente";
    }

    @Override
    protected String getVistaHabilitar() {
        return "cliente/habilitarcliente";
    }

    @Override
    protected String getNombreLista() {
        return "listacliente";
    }

    @Override
    protected String getNombreObjeto() {
        return "cliente";
    }

    @Override
    protected ClienteDTO crearObjeto() {
        ClienteDTO cliente = new ClienteDTO();
        cliente.setDistrito(new DistritoDTO());
        cliente.setSexo(new SexoDTO());
        cliente.setTipodocumento(new TipoDocumentoDTO());
        // cliente.setEstadocivil(new EstadoCivilDTO());
        return cliente;
    }

    @Override
    protected void cargarCombos(Model modelo) {
        modelo.addAttribute("listadistrito", servicioDis.findAllCustom());
        modelo.addAttribute("listasexo", servicioSex.findAllCustom());
        modelo.addAttribute("listatipodocumento", servicioTipD.findAllCustom());
        modelo.addAttribute("listaestadocivil", servicioEstC.findAllCustom());
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("cliente") ClienteDTO obj) {
        servicio.add(obj);
        return "redirect:/cliente/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("cliente") ClienteDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/cliente/listar";
    }
}
