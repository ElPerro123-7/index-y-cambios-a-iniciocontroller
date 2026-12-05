package pe.com.pukaraladrillos.controller.generic;

import org.springframework.data.domain.Page;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import pe.com.pukaraladrillos.service.generic.GenericoService;

public abstract class GenericoController<T> {

    protected abstract GenericoService<T> getServicio();

    protected abstract String getRuta();

    protected abstract String getVistaListar();

    protected abstract String getVistaRegistrar();

    protected abstract String getVistaActualizar();

    protected abstract String getVistaHabilitar();

    protected abstract String getNombreLista();

    protected abstract String getNombreObjeto();

    protected abstract T crearObjeto();

    protected void cargarCombos(Model modelo) {
        // Se sobrescribe si el formulario tiene combos
    }

    protected int validarCantidad(int cantidad) {
        return Math.max(1, Math.min(cantidad, 100));
    }

    protected void cargarPaginacion(Model modelo, Page<T> resultado, int cantidad) {
        modelo.addAttribute("paginaactual", resultado.getNumber());
        modelo.addAttribute("totalpaginas", resultado.getTotalPages());
        modelo.addAttribute("totalregistros", resultado.getTotalElements());
        modelo.addAttribute("cantidad", cantidad);
    }

    protected Page<T> obtenerPagina(int pagina, int cantidad, boolean personalizado) {
        pagina = Math.max(pagina, 0);
        cantidad = validarCantidad(cantidad);
        Page<T> resultado;
        if (personalizado) {
            resultado = getServicio().findCustomPage(pagina, cantidad);
        } else {
            resultado = getServicio().findPage(pagina, cantidad);
        }
        if (resultado.getTotalPages() > 0 && pagina >= resultado.getTotalPages()) {
            pagina = resultado.getTotalPages() - 1;
            if (personalizado) {
                resultado = getServicio().findCustomPage(pagina, cantidad);
            } else {
                resultado = getServicio().findPage(pagina, cantidad);
            }
        }
        return resultado;
    }

    @GetMapping("/listar")
    public String listar(Model modelo,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int cantidad) {
        cantidad = validarCantidad(cantidad);
        Page<T> resultado = obtenerPagina(pagina, cantidad, true);
        modelo.addAttribute(getNombreLista(), resultado.getContent());
        cargarPaginacion(modelo, resultado, cantidad);
        return getVistaListar();
    }

    @GetMapping("/listartodo")
    public String listartodo(Model modelo,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int cantidad) {
        cantidad = validarCantidad(cantidad);
        Page<T> resultado = obtenerPagina(pagina, cantidad, false);
        modelo.addAttribute(getNombreLista(), resultado.getContent());
        cargarPaginacion(modelo, resultado, cantidad);
        return getVistaListar();
    }

    @GetMapping("/registro")
    public String registro(Model modelo) {
        modelo.addAttribute(getNombreObjeto(), crearObjeto());
        cargarCombos(modelo);
        return getVistaRegistrar();
    }

    @GetMapping("/actualiza/{id}")
    public String actualizarVista(@PathVariable Long id, Model modelo) {
        modelo.addAttribute(getNombreObjeto(), getServicio().findById(id));
        cargarCombos(modelo);
        return getVistaActualizar();
    }

    @GetMapping("/habilita")
    public String habilitarVista(Model modelo,
            @RequestParam(defaultValue = "0") int pagina,
            @RequestParam(defaultValue = "10") int cantidad) {
        cantidad = validarCantidad(cantidad);
        Page<T> resultado = obtenerPagina(pagina, cantidad, false);
        modelo.addAttribute(getNombreLista(), resultado.getContent());
        cargarPaginacion(modelo, resultado, cantidad);
        return getVistaHabilitar();
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        getServicio().delete(id);
        return "redirect:/" + getRuta() + "/listar";
    }

    @GetMapping("/habilitar/{id}")
    public String habilitar(@PathVariable Long id) {
        getServicio().enable(id);
        return "redirect:/" + getRuta() + "/habilita";
    }

    @GetMapping("/deshabilitar/{id}")
    public String deshabilitar(@PathVariable Long id) {
        getServicio().delete(id);
        return "redirect:/" + getRuta() + "/habilita";
    }

    @PostMapping("/registrar")
    public String registrar(@ModelAttribute T obj) {
        getServicio().add(obj);
        return "redirect:/" + getRuta() + "/listar";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizar(@ModelAttribute T obj, @PathVariable Long id) {
        getServicio().update(obj, id);
        return "redirect:/" + getRuta() + "/listar";
    }
}
