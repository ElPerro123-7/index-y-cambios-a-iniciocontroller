package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.ProductoLadrilloDTO;
import pe.com.pukaraladrillos.dto.TipoLadrilloDTO;
import pe.com.pukaraladrillos.dto.UnidadMedidaDTO;
import pe.com.pukaraladrillos.service.ProductoLadrilloService;
import pe.com.pukaraladrillos.service.TipoLadrilloService;
import pe.com.pukaraladrillos.service.UnidadMedidaService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/productoladrillo")
public class ProductoLadrilloController extends GenericoController<ProductoLadrilloDTO> {

    // Inyeccion de dependencias
    private final ProductoLadrilloService servicio;
    private final TipoLadrilloService servicioTipL;
    private final UnidadMedidaService servicioUniM;

    public ProductoLadrilloController(
            ProductoLadrilloService servicio,
            TipoLadrilloService servicioTipL,
            UnidadMedidaService servicioUniM) {
        this.servicio = servicio;
        this.servicioTipL = servicioTipL;
        this.servicioUniM = servicioUniM;
    }

    @Override protected GenericoService<ProductoLadrilloDTO> getServicio() { return servicio; }
    @Override protected String getRuta() { return "productoladrillo"; }
    @Override protected String getVistaListar() { return "productoladrillo/listarproductoladrillo"; }
    @Override protected String getVistaRegistrar() { return "productoladrillo/registrarproductoladrillo"; }
    @Override protected String getVistaActualizar() { return "productoladrillo/actualizarproductoladrillo"; }
    @Override protected String getVistaHabilitar() { return "productoladrillo/habilitarproductoladrillo"; }
    @Override protected String getNombreLista() { return "listaproductoladrillo"; }
    @Override protected String getNombreObjeto() { return "productoladrillo"; }

    @Override
    protected ProductoLadrilloDTO crearObjeto() {
        ProductoLadrilloDTO producto = new ProductoLadrilloDTO();
        producto.setTipoladrillo(new TipoLadrilloDTO());
        producto.setUnidadmedida(new UnidadMedidaDTO());
        return producto;
    }

    // Cargar ComboBox de Tipo de Ladrillo y Unidad de Medida
    @Override
    protected void cargarCombos(Model modelo) {
        modelo.addAttribute("listatipoladrillo", servicioTipL.findAllCustom());
        modelo.addAttribute("listaunidadmedida", servicioUniM.findAllCustom());
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("productoladrillo") ProductoLadrilloDTO obj) {
        servicio.add(obj);
        return "redirect:/productoladrillo/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("productoladrillo") ProductoLadrilloDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/productoladrillo/listar";
    }
}
