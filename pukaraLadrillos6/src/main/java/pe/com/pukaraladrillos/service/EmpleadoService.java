package pe.com.pukaraladrillos.service;

import pe.com.pukaraladrillos.dto.EmpleadoDTO;
import pe.com.pukaraladrillos.entity.EmpleadoEntity;
import pe.com.pukaraladrillos.service.generic.GenericoService;

public interface EmpleadoService extends GenericoService<EmpleadoDTO> {
    EmpleadoEntity findByUsuario(String usuario);
}
