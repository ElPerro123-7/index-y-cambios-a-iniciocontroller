package pe.com.pukaraladrillos.controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import pe.com.pukaraladrillos.dto.ClienteDTO;
import pe.com.pukaraladrillos.dto.DetallePedidoDTO;
import pe.com.pukaraladrillos.dto.DistritoDTO;
import pe.com.pukaraladrillos.dto.EmpleadoDTO;
import pe.com.pukaraladrillos.dto.PedidoDTO;
import pe.com.pukaraladrillos.dto.ProductoLadrilloDTO;
import pe.com.pukaraladrillos.entity.EmpleadoEntity;
import pe.com.pukaraladrillos.service.ClienteService;
import pe.com.pukaraladrillos.service.DistritoService;
import pe.com.pukaraladrillos.service.EmpleadoService;
import pe.com.pukaraladrillos.service.PedidoService;
import pe.com.pukaraladrillos.service.ProductoLadrilloService;

@Controller
@RequestMapping("/pedido")
public class PedidoController {

    private final PedidoService servicio;
    private final ClienteService serviciocli;
    private final EmpleadoService servicioemp;
    private final DistritoService serviciodis;
    private final ProductoLadrilloService serviciopro;

    public PedidoController(
            PedidoService servicio,
            ClienteService serviciocli,
            EmpleadoService servicioemp,
            DistritoService serviciodis,
            ProductoLadrilloService serviciopro) {
        this.servicio = servicio;
        this.serviciocli = serviciocli;
        this.servicioemp = servicioemp;
        this.serviciodis = serviciodis;
        this.serviciopro = serviciopro;
    }

    @GetMapping("/listar")
    public String mostrarListarPedido(Model modelo) {
        modelo.addAttribute("listapedido", servicio.findAllCustom());
        return "pedido/listarpedido";
    }

    // Anular
    @GetMapping("/anular/{id}")
    public String anularPedido(@PathVariable Long id) {
        servicio.delete(id);
        return "redirect:/pedido/listar";
    }
    
    @GetMapping("/habilita")
    public String mostrarHabilitarPedido(Model modelo) {
        modelo.addAttribute("listapedido", servicio.findAll());
        return "pedido/habilitarpedido";
    }

    // Habilitar
    @GetMapping("/habilitar/{id}")
    public String habilitarPedido(@PathVariable Long id) {
        servicio.enable(id);
        return "redirect:/pedido/listar";
    }

    // Detalle de pedido
    @GetMapping("/detalle/{id}")
    public String mostrarDetallePedido(Model modelo, @PathVariable Long id) {
        PedidoDTO pedido = servicio.findById(id);

        modelo.addAttribute("pedido", pedido);
        modelo.addAttribute("detalle", pedido.getDetalles());
        modelo.addAttribute("subtotal", pedido.getSubtotal());
        modelo.addAttribute("igv", pedido.getIgv());
        modelo.addAttribute("total", pedido.getTotal());
        return "pedido/detallepedido";
    }

    @GetMapping("/registrar")
    public String mostrarRegistrarPedido(Model modelo, Authentication authentication) {
        modelo.addAttribute("listacliente", serviciocli.findAllCustom());
        modelo.addAttribute("listadistrito", serviciodis.findAllCustom());
        modelo.addAttribute("listaproducto", serviciopro.findAllCustom());
        modelo.addAttribute("siguientenumero", servicio.setCode());

        EmpleadoEntity empleadoActual = null;
        if (authentication != null) {
            empleadoActual = servicioemp.findByUsuario(authentication.getName());
        }
        modelo.addAttribute("empleadoActual", empleadoActual);

        return "pedido/registrarpedido";
    }

    @PostMapping("/registrar")
    public String registrarPedido(
            @RequestParam("cboCliente") Long codcli,
            @RequestParam(value = "codEmp", required = false) Long codemp,
            @RequestParam("cboDistrito") Long coddis,
            @RequestParam("fecEntrega") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaEntrega,
            @RequestParam("dirEntrega") String direccionEntrega,
            @RequestParam(value = "observacion", required = false) String observacion,
            @RequestParam(value = "chkEst", defaultValue = "false") Boolean estado,
            @RequestParam("productos") Long[] productos,
            @RequestParam("cantidades") Integer[] cantidades,
            @RequestParam("precios") Double[] precios,
            Authentication authentication) { // Autenticacion

        PedidoDTO pedido = new PedidoDTO();
        pedido.setFechaEntrega(fechaEntrega);
        pedido.setDireccionEntrega(direccionEntrega);
        pedido.setObservacion(observacion);
        pedido.setEstado(estado);

        ClienteDTO cliente = new ClienteDTO();
        cliente.setCodigo(codcli);
        pedido.setCliente(cliente);

        // Autenticacion de empleado
        EmpleadoDTO empleado = new EmpleadoDTO();
        if (authentication != null) {
            EmpleadoEntity empSesion = servicioemp.findByUsuario(authentication.getName());
            empleado.setCodigo(empSesion != null ? empSesion.getCodigo() : codemp);
        } else {
            empleado.setCodigo(codemp);
        }
        pedido.setEmpleado(empleado);

        DistritoDTO distrito = new DistritoDTO();
        distrito.setCodigo(coddis);
        pedido.setDistrito(distrito);

        List<DetallePedidoDTO> detalles = new ArrayList<>();
        for (int i = 0; i < productos.length; i++) {
            DetallePedidoDTO detalle = new DetallePedidoDTO();

            ProductoLadrilloDTO producto = new ProductoLadrilloDTO();
            producto.setCodigo(productos[i]);

            detalle.setProducto(producto);
            detalle.setCantidad(cantidades[i]);
            detalle.setPrecio(precios[i]);

            detalles.add(detalle);
        }

        pedido.setDetalles(detalles);
        servicio.add(pedido);

        return "redirect:/pedido/listar";
    }
}