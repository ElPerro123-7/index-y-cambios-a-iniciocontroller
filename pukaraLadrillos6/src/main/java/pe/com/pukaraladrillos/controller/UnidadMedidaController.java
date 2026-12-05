package pe.com.pukaraladrillos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import pe.com.pukaraladrillos.controller.generic.GenericoController;
import pe.com.pukaraladrillos.dto.UnidadMedidaDTO;
import pe.com.pukaraladrillos.service.UnidadMedidaService;
import pe.com.pukaraladrillos.service.generic.GenericoService;

@Controller
@RequestMapping("/unidadmedida")
public class UnidadMedidaController extends GenericoController<UnidadMedidaDTO> {

    private final UnidadMedidaService servicio;

    public UnidadMedidaController(UnidadMedidaService servicio) {
        this.servicio = servicio;
    }

    @Override
    protected GenericoService<UnidadMedidaDTO> getServicio() {
        return servicio;
    }

    @Override
    protected String getRuta() {
        return "unidadmedida";
    }

    @Override
    protected String getVistaListar() {
        return "unidadmedida/listarunidadmedida";
    }

    @Override
    protected String getVistaRegistrar() {
        return "unidadmedida/registrarunidadmedida";
    }

    @Override
    protected String getVistaActualizar() {
        return "unidadmedida/actualizarunidadmedida";
    }

    @Override
    protected String getVistaHabilitar() {
        return "unidadmedida/habilitarunidadmedida";
    }

    @Override
    protected String getNombreLista() {
        return "listaunidadmedida";
    }

    @Override
    protected String getNombreObjeto() {
        return "unidadmedida";
    }

    @Override
    protected UnidadMedidaDTO crearObjeto() {
        return new UnidadMedidaDTO();
    }

    @Override
    @PostMapping("/registrar")
    public String registrar(@ModelAttribute("unidadmedida") UnidadMedidaDTO obj) {
        servicio.add(obj);
        return "redirect:/unidadmedida/listar";
    }

    @Override
    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute("unidadmedida") UnidadMedidaDTO obj, @PathVariable Long id) {
        servicio.update(obj, id);
        return "redirect:/unidadmedida/listar";
    }
}