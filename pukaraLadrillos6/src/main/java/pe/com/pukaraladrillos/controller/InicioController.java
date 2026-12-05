package pe.com.pukaraladrillos.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import pe.com.pukaraladrillos.security.EmpleadoUserDetails;

@Controller
public class InicioController {

    @GetMapping("/index")
    public String mostrarInicio() {
        return "index";
    }

    @GetMapping("/menuprincipal")
    public String mostrarMenuPrincipal(Model modelo,
            @AuthenticationPrincipal EmpleadoUserDetails empleado) {
        if (empleado != null) {
            modelo.addAttribute("nombrecompleto", empleado.getNombrecompleto());
            modelo.addAttribute("codigo", empleado.getCodigo());
            modelo.addAttribute("usuario", empleado.getUsuario());
            modelo.addAttribute("rol", empleado.getRol());
        }
        return "menuprincipal";
    }
}
