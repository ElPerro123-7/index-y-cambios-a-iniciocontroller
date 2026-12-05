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

import pe.com.pukaraladrillos.dto.EstadoCivilDTO;
import pe.com.pukaraladrillos.entity.EstadoCivilEntity;
import pe.com.pukaraladrillos.repository.EstadoCivilRepository;
import pe.com.pukaraladrillos.service.EstadoCivilService;

@Service
public class EstadoCivilServiceImpl implements EstadoCivilService {

    private final EstadoCivilRepository repositorio;
    private final ModelMapper modelMapper;

    public EstadoCivilServiceImpl(EstadoCivilRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstadoCivilDTO> findAll() {
        List<EstadoCivilEntity> lista = repositorio.findAll();
        return lista.stream().map(c -> modelMapper.map(c, EstadoCivilDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EstadoCivilDTO> findAllCustom() {
        List<EstadoCivilEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(c -> modelMapper.map(c, EstadoCivilDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public EstadoCivilDTO findById(Long id) {
        EstadoCivilEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("EstadoCivil no encontrado con código: " + id));
        return modelMapper.map(entidad, EstadoCivilDTO.class);
    }

    @Override
    @Transactional
    public EstadoCivilDTO add(EstadoCivilDTO obj) {
        EstadoCivilEntity objestc = modelMapper.map(obj, EstadoCivilEntity.class);
        objestc.setCodigo(null);
        return modelMapper.map(repositorio.save(objestc), EstadoCivilDTO.class);
    }

    @Override
    @Transactional
    public EstadoCivilDTO update(EstadoCivilDTO obj, Long id) {
        EstadoCivilEntity objestc = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("EstadoCivil no encontrado con código: " + id));
        modelMapper.map(obj, objestc);
        objestc.setCodigo(id);
        return modelMapper.map(repositorio.save(objestc), EstadoCivilDTO.class);
    }

    @Override
    @Transactional
    public EstadoCivilDTO delete(Long id) {
        EstadoCivilEntity objestc = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("EstadoCivil no encontrado con código: " + id));
        objestc.setEstado(false);
        return modelMapper.map(repositorio.save(objestc), EstadoCivilDTO.class);
    }

    @Override
    @Transactional
    public EstadoCivilDTO enable(Long id) {
        EstadoCivilEntity objestc = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("EstadoCivil no encontrado con código: " + id));
        objestc.setEstado(true);
        return modelMapper.map(repositorio.save(objestc), EstadoCivilDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EstadoCivilDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<EstadoCivilEntity> page = repositorio.findAll(pageable);
        return page.map(c -> modelMapper.map(c, EstadoCivilDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EstadoCivilDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<EstadoCivilEntity> page = repositorio.findAllCustom(pageable);
        return page.map(c -> modelMapper.map(c, EstadoCivilDTO.class));
    }
}
