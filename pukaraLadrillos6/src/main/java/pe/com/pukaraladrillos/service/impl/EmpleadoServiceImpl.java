package pe.com.pukaraladrillos.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import pe.com.pukaraladrillos.dto.EmpleadoDTO;
import pe.com.pukaraladrillos.entity.DistritoEntity;
import pe.com.pukaraladrillos.entity.EmpleadoEntity;
import pe.com.pukaraladrillos.entity.EstadoCivilEntity;
import pe.com.pukaraladrillos.entity.RolEntity;
import pe.com.pukaraladrillos.entity.SexoEntity;
import pe.com.pukaraladrillos.entity.TipoDocumentoEntity;
import pe.com.pukaraladrillos.repository.EmpleadoRepository;
import pe.com.pukaraladrillos.service.EmpleadoService;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    private final EmpleadoRepository repositorio;
    private final ModelMapper modelMapper;
    private final EntityManager entityManager;
    private final PasswordEncoder passwordEncoder;

    public EmpleadoServiceImpl(
            EmpleadoRepository repositorio,
            ModelMapper modelMapper,
            EntityManager entityManager,
            PasswordEncoder passwordEncoder) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
        this.entityManager = entityManager;
        this.passwordEncoder = passwordEncoder;
    }

    private EmpleadoDTO convertirADTO(EmpleadoEntity entidad) {
        EmpleadoDTO dto = modelMapper.map(entidad, EmpleadoDTO.class);
        dto.setFechanacimiento(entidad.getFechanacimiento());
        return dto;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmpleadoDTO> findAll() {
        return repositorio.findAll().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmpleadoDTO> findAllCustom() {
        return repositorio.findAllCustom().stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public EmpleadoDTO findById(Long id) {
        EmpleadoEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con código: " + id));
        return convertirADTO(entidad);
    }

    @Override
    @Transactional
    public EmpleadoDTO add(EmpleadoDTO obj) {
        EmpleadoEntity objemp = modelMapper.map(obj, EmpleadoEntity.class);
        objemp.setCodigo(null);
        objemp.setFechanacimiento(obj.getFechanacimiento());

        if (obj.getEstado() == null) {
            objemp.setEstado(true);
        }

        if (obj.getClave() != null && !obj.getClave().isBlank()) {
            objemp.setClave(encriptarSiEsTextoPlano(obj.getClave()));
        }

        objemp.setDistrito(null);
        objemp.setSexo(null);
        objemp.setRol(null);
        objemp.setTipodocumento(null);

        mapearForaneas(obj, objemp);
        return convertirADTO(repositorio.save(objemp));
    }

    @Override
    @Transactional
    public EmpleadoDTO update(EmpleadoDTO obj, Long id) {
        EmpleadoEntity objemp = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con código: " + id));

        String claveActual = objemp.getClave();
        DistritoEntity distritoActual = objemp.getDistrito();
        SexoEntity sexoActual = objemp.getSexo();
        RolEntity rolActual = objemp.getRol();
        TipoDocumentoEntity tipoDocActual = objemp.getTipodocumento();
        EstadoCivilEntity estadoCivilActual = objemp.getEstadocivil();
        
        objemp.setDistrito(null);
        objemp.setSexo(null);
        objemp.setRol(null);
        objemp.setTipodocumento(null);
        objemp.setEstadocivil(null);
        
        modelMapper.map(obj, objemp);
        objemp.setCodigo(id);
        objemp.setFechanacimiento(obj.getFechanacimiento());

        String nuevaClave = obj.getClave();
        if (nuevaClave == null || nuevaClave.isBlank() || nuevaClave.equals(claveActual)) {
            objemp.setClave(claveActual);
        } else {
            objemp.setClave(encriptarSiEsTextoPlano(nuevaClave));
        }

        if (obj.getEstado() == null) {
            objemp.setEstado(objemp.getEstado() != null ? objemp.getEstado() : true);
        }

        objemp.setDistrito(distritoActual);
        objemp.setSexo(sexoActual);
        objemp.setRol(rolActual);
        objemp.setTipodocumento(tipoDocActual);
        objemp.setEstadocivil(estadoCivilActual);
        
        mapearForaneas(obj, objemp);
        return convertirADTO(repositorio.save(objemp));
    }

    private String encriptarSiEsTextoPlano(String clave) {
        if (clave.startsWith("$2a$") || clave.startsWith("$2b$") || clave.startsWith("$2y$")) {
            return clave;
        }
        return passwordEncoder.encode(clave);
    }

    private void mapearForaneas(EmpleadoDTO dto, EmpleadoEntity entidad) {
        if (dto.getDistrito() != null && dto.getDistrito().getCodigo() != null) {
            entidad.setDistrito(entityManager.find(DistritoEntity.class, dto.getDistrito().getCodigo()));
        }
        if (dto.getSexo() != null && dto.getSexo().getCodigo() != null) {
            entidad.setSexo(entityManager.find(SexoEntity.class, dto.getSexo().getCodigo()));
        }
        if (dto.getRol() != null && dto.getRol().getCodigo() != null) {
            entidad.setRol(entityManager.find(RolEntity.class, dto.getRol().getCodigo()));
        }
        if (dto.getTipodocumento() != null && dto.getTipodocumento().getCodigo() != null) {
            entidad.setTipodocumento(entityManager.find(TipoDocumentoEntity.class, dto.getTipodocumento().getCodigo()));
        }
        if (dto.getEstadocivil() != null && dto.getEstadocivil().getCodigo() != null) {
            entidad.setEstadocivil(entityManager.find(EstadoCivilEntity.class, dto.getEstadocivil().getCodigo()));
        }
    }

    @Override
    @Transactional
    public EmpleadoDTO delete(Long id) {
        EmpleadoEntity objemp = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con código: " + id));
        objemp.setEstado(false);
        return convertirADTO(repositorio.save(objemp));
    }

    @Override
    @Transactional
    public EmpleadoDTO enable(Long id) {
        EmpleadoEntity objemp = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con código: " + id));
        objemp.setEstado(true);
        return convertirADTO(repositorio.save(objemp));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmpleadoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<EmpleadoEntity> page = repositorio.findAll(pageable);
        return page.map(this::convertirADTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmpleadoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<EmpleadoEntity> page = repositorio.findAllCustom(pageable);
        return page.map(this::convertirADTO);
    }

    @Override
    @Transactional(readOnly = true)
    public EmpleadoEntity findByUsuario(String usuario) {
        return repositorio.findByUsuario(usuario).orElse(null);
    }
}