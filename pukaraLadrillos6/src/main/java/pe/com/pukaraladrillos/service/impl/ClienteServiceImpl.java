package pe.com.pukaraladrillos.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import pe.com.pukaraladrillos.dto.ClienteDTO;
import pe.com.pukaraladrillos.entity.ClienteEntity;
import pe.com.pukaraladrillos.entity.DistritoEntity;
import pe.com.pukaraladrillos.entity.SexoEntity;
import pe.com.pukaraladrillos.entity.TipoDocumentoEntity;
import pe.com.pukaraladrillos.repository.ClienteRepository;
import pe.com.pukaraladrillos.service.ClienteService;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository repositorio;
    private final ModelMapper modelMapper;
    private final EntityManager entityManager;

    public ClienteServiceImpl(ClienteRepository repositorio, ModelMapper modelMapper, EntityManager entityManager) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
        this.entityManager = entityManager;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteDTO> findAll() {
        List<ClienteEntity> lista = repositorio.findAll();
        return lista.stream().map(c -> modelMapper.map(c, ClienteDTO.class)).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClienteDTO> findAllCustom() {
        List<ClienteEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(c -> modelMapper.map(c, ClienteDTO.class)).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ClienteDTO findById(Long id) {
        ClienteEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con código: " + id));
        return modelMapper.map(entidad, ClienteDTO.class);
    }

    @Override
    @Transactional
    public ClienteDTO add(ClienteDTO obj) {
        ClienteEntity objcli = modelMapper.map(obj, ClienteEntity.class);
        objcli.setCodigo(null);
        if (obj.getEstado() == null) {
            objcli.setEstado(false);
        }
        mapearForaneas(obj, objcli);
        return modelMapper.map(repositorio.save(objcli), ClienteDTO.class);
    }

    @Override
    @Transactional
    public ClienteDTO update(ClienteDTO obj, Long id) {
        ClienteEntity objcli = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con código: " + id));
        modelMapper.map(obj, objcli);
        objcli.setCodigo(id);
        if (obj.getEstado() == null) {
            objcli.setEstado(false);
        }
        mapearForaneas(obj, objcli);
        return modelMapper.map(repositorio.save(objcli), ClienteDTO.class);
    }

    private void mapearForaneas(ClienteDTO dto, ClienteEntity entidad) {
        if (dto.getDistrito() != null && dto.getDistrito().getCodigo() != null) {
            entidad.setDistrito(entityManager.find(DistritoEntity.class, dto.getDistrito().getCodigo()));
        }
        if (dto.getSexo() != null && dto.getSexo().getCodigo() != null) {
            entidad.setSexo(entityManager.find(SexoEntity.class, dto.getSexo().getCodigo()));
        }
        if (dto.getTipodocumento() != null && dto.getTipodocumento().getCodigo() != null) {
            entidad.setTipodocumento(entityManager.find(TipoDocumentoEntity.class, dto.getTipodocumento().getCodigo()));
        }
        /*
         * if (dto.getEstadocivil() != null && dto.getEstadocivil().getCodigo() != null)
         * {
         * entidad.setEstadocivil(entityManager.find(EstadoCivilEntity.class,
         * dto.getEstadocivil().getCodigo()));
         * }
         */
    }

    @Override
    @Transactional
    public ClienteDTO delete(Long id) {
        ClienteEntity objcli = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con código: " + id));
        objcli.setEstado(false);
        return modelMapper.map(repositorio.save(objcli), ClienteDTO.class);
    }

    @Override
    @Transactional
    public ClienteDTO enable(Long id) {
        ClienteEntity objcli = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con código: " + id));
        objcli.setEstado(true);
        return modelMapper.map(repositorio.save(objcli), ClienteDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ClienteDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<ClienteEntity> page = repositorio.findAll(pageable);
        return page.map(c -> modelMapper.map(c, ClienteDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ClienteDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<ClienteEntity> page = repositorio.findAllCustom(pageable);
        return page.map(c -> modelMapper.map(c, ClienteDTO.class));
    }
}
