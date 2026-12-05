package pe.com.pukaraladrillos.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.com.pukaraladrillos.dto.ProductoLadrilloDTO;
import pe.com.pukaraladrillos.restcontroller.generic.GenericoRestController;
import pe.com.pukaraladrillos.service.ProductoLadrilloService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@RestController
@RequestMapping("/api/productoladrillo")
public class ProductoLadrilloRestController extends GenericoRestController<ProductoLadrilloDTO> {

    private final ProductoLadrilloService servicio;

    public ProductoLadrilloRestController(ProductoLadrilloService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<ProductoLadrilloDTO> getServicio() {
        return servicio;
    }
}