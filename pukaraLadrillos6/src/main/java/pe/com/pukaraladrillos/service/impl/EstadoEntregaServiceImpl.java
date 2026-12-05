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

import pe.com.pukaraladrillos.dto.EstadoEntregaDTO;
import pe.com.pukaraladrillos.entity.EstadoEntregaEntity;
import pe.com.pukaraladrillos.repository.EstadoEntregaRepository;
import pe.com.pukaraladrillos.service.EstadoEntregaService;

@Service
public class EstadoEntregaServiceImpl implements EstadoEntregaService {

    private final EstadoEntregaRepository repositorio;
    private final ModelMapper modelMapper;

    public EstadoEntregaServiceImpl(EstadoEntregaRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstadoEntregaDTO> findAll() {
        List<EstadoEntregaEntity> lista = repositorio.findAll();
        return lista.stream().map(e -> modelMapper.map(e, EstadoEntregaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstadoEntregaDTO> findAllCustom() {
        List<EstadoEntregaEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(e -> modelMapper.map(e, EstadoEntregaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public EstadoEntregaDTO findById(Long id) {
        EstadoEntregaEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Estado de entrega no encontrado con código: " + id));
        return modelMapper.map(entidad, EstadoEntregaDTO.class);
    }

    @Override
    @Transactional
    public EstadoEntregaDTO add(EstadoEntregaDTO obj) {
        EstadoEntregaEntity objest = modelMapper.map(obj, EstadoEntregaEntity.class);
        //asignamos null a codigo
        objest.setCodigo(null);
        if (objest.getEstado() == null) {
            objest.setEstado(true);
        }
        return modelMapper.map(repositorio.save(objest), EstadoEntregaDTO.class);
    }

    @Override
    @Transactional
    public EstadoEntregaDTO update(EstadoEntregaDTO obj, Long id) {
        EstadoEntregaEntity objest = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Estado de entrega no encontrado con código: " + id));
        Boolean estadoActual = objest.getEstado();
        modelMapper.map(obj, objest);
        objest.setCodigo(id);
        //si el formulario no envia el estado, se conserva el actual
        if (objest.getEstado() == null) {
            objest.setEstado(estadoActual);
        }
        return modelMapper.map(repositorio.save(objest), EstadoEntregaDTO.class);
    }

    @Override
    @Transactional
    public EstadoEntregaDTO delete(Long id) {
        EstadoEntregaEntity objest = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Estado de entrega no encontrado con código: " + id));
        objest.setEstado(false);
        return modelMapper.map(repositorio.save(objest), EstadoEntregaDTO.class);
    }

    @Override
    @Transactional
    public EstadoEntregaDTO enable(Long id) {
        EstadoEntregaEntity objest = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Estado de entrega no encontrado con código: " + id));
        objest.setEstado(true);
        return modelMapper.map(repositorio.save(objest), EstadoEntregaDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EstadoEntregaDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<EstadoEntregaEntity> page = repositorio.findAll(pageable);
        return page.map(e -> modelMapper.map(e, EstadoEntregaDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EstadoEntregaDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<EstadoEntregaEntity> page = repositorio.findAllCustom(pageable);
        return page.map(e -> modelMapper.map(e, EstadoEntregaDTO.class));
    }
}
