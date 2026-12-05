package pe.com.pukaraladrillos.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import pe.com.pukaraladrillos.dto.ConductorDTO;
import pe.com.pukaraladrillos.dto.EstadoEntregaDTO;
import pe.com.pukaraladrillos.dto.PedidoDTO;
import pe.com.pukaraladrillos.dto.SeguimientoEntregaDTO;
import pe.com.pukaraladrillos.dto.VehiculoDTO;
import pe.com.pukaraladrillos.service.ConductorService;
import pe.com.pukaraladrillos.service.EstadoEntregaService;
import pe.com.pukaraladrillos.service.PedidoService;
import pe.com.pukaraladrillos.service.SeguimientoEntregaService;
import pe.com.pukaraladrillos.service.VehiculoService;

@Controller
@RequestMapping("/seguimientoentrega")
public class SeguimientoEntregaController {

    private final SeguimientoEntregaService seguimientoService;
    private final PedidoService pedidoService;
    private final EstadoEntregaService estadoEntregaService;
    private final ConductorService conductorService;
    private final VehiculoService vehiculoService;

    public SeguimientoEntregaController(
            SeguimientoEntregaService seguimientoService,
            PedidoService pedidoService,
            EstadoEntregaService estadoEntregaService,
            ConductorService conductorService,
            VehiculoService vehiculoService) {
        this.seguimientoService = seguimientoService;
        this.pedidoService = pedidoService;
        this.estadoEntregaService = estadoEntregaService;
        this.conductorService = conductorService;
        this.vehiculoService = vehiculoService;
    }

    @GetMapping("/listar")
    public String listar(@RequestParam(name = "pagina", defaultValue = "0") int pagina, Model model) {
        Page<SeguimientoEntregaDTO> page = seguimientoService.findCustomPage(Math.max(pagina, 0), 10);
        model.addAttribute("listaseguimiento", page.getContent());
        model.addAttribute("totalregistros", page.getTotalElements());
        model.addAttribute("paginaactual", page.getNumber());
        model.addAttribute("totalpaginas", page.getTotalPages());
        return "seguimientoentrega/listarseguimiento";
    }

    @GetMapping("/habilita")
    public String habilita(@RequestParam(name = "pagina", defaultValue = "0") int pagina, Model model) {
        Page<SeguimientoEntregaDTO> page = seguimientoService.findPage(Math.max(pagina, 0), 10);
        model.addAttribute("listaseguimiento", page.getContent());
        model.addAttribute("totalregistros", page.getTotalElements());
        model.addAttribute("paginaactual", page.getNumber());
        model.addAttribute("totalpaginas", page.getTotalPages());
        return "seguimientoentrega/habilitarseguimiento";
    }

    @GetMapping("/registro/{nroped}")
    public String registro(@PathVariable Long nroped, Model model) {
        // el historial viene ordenado del evento mas reciente al mas antiguo
        List<SeguimientoEntregaDTO> historial = seguimientoService.findByPedidoCodigo(nroped);
        SeguimientoEntregaDTO seguimiento = new SeguimientoEntregaDTO();
        seguimiento.setPedido(new PedidoDTO());
        seguimiento.setEstadoEntrega(new EstadoEntregaDTO());
        seguimiento.setConductor(new ConductorDTO());
        seguimiento.setVehiculo(new VehiculoDTO());

        // Si ya existe al menos un seguimiento previo, copiar el conductor y vehiculo del mas reciente
        if (historial != null && !historial.isEmpty()) {
            SeguimientoEntregaDTO ultimo = historial.get(0);
            if (ultimo.getConductor() != null) {
                seguimiento.setConductor(ultimo.getConductor());
            }
            if (ultimo.getVehiculo() != null) {
                seguimiento.setVehiculo(ultimo.getVehiculo());
            }
        }

        model.addAttribute("pedido", pedidoService.findById(nroped));
        model.addAttribute("listaestadoentrega", estadoEntregaService.findAllCustom());
        model.addAttribute("historial", historial);
        model.addAttribute("seguimiento", seguimiento);

        model.addAttribute("listaconductor", conductorService.findAllCustom());
        model.addAttribute("listavehiculo", vehiculoService.findAllCustom());
        return "seguimientoentrega/registrarseguimiento";
    }

    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("seguimiento") SeguimientoEntregaDTO obj) {
        seguimientoService.add(obj);
        return "redirect:/seguimientoentrega/listar";
    }

    @GetMapping("/anular/{id}")
    public String anular(@PathVariable Long id) {
        seguimientoService.delete(id);
        return "redirect:/seguimientoentrega/habilita";
    }

    @GetMapping("/habilitar/{id}")
    public String habilitar(@PathVariable Long id) {
        seguimientoService.enable(id);
        return "redirect:/seguimientoentrega/habilita";
    }
    


}