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

import pe.com.pukaraladrillos.dto.RolDTO;
import pe.com.pukaraladrillos.entity.RolEntity;
import pe.com.pukaraladrillos.repository.RolRepository;
import pe.com.pukaraladrillos.service.RolService;

@Service
public class RolServiceImpl implements RolService {

    private final RolRepository repositorio;
    private final ModelMapper modelMapper;

    public RolServiceImpl(RolRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<RolDTO> findAll() {
        List<RolEntity> lista = repositorio.findAll();
        return lista.stream().map(c -> modelMapper.map(c, RolDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<RolDTO> findAllCustom() {
        List<RolEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(c -> modelMapper.map(c, RolDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public RolDTO findById(Long id) {
        RolEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado con código: " + id));
        return modelMapper.map(entidad, RolDTO.class);
    }

    @Override
    @Transactional
    public RolDTO add(RolDTO obj) {
        RolEntity objrol = modelMapper.map(obj, RolEntity.class);
        objrol.setCodigo(null);
        return modelMapper.map(repositorio.save(objrol), RolDTO.class);
    }

    @Override
    @Transactional
    public RolDTO update(RolDTO obj, Long id) {
        RolEntity objrol = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado con código: " + id));
        modelMapper.map(obj, objrol);
        objrol.setCodigo(id);
        return modelMapper.map(repositorio.save(objrol), RolDTO.class);
    }

    @Override
    @Transactional
    public RolDTO delete(Long id) {
        RolEntity objrol = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado con código: " + id));
        objrol.setEstado(false);
        return modelMapper.map(repositorio.save(objrol), RolDTO.class);
    }

    @Override
    @Transactional
    public RolDTO enable(Long id) {
        RolEntity objrol = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado con código: " + id));
        objrol.setEstado(true);
        return modelMapper.map(repositorio.save(objrol), RolDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RolDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<RolEntity> page = repositorio.findAll(pageable);
        return page.map(c -> modelMapper.map(c, RolDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<RolDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<RolEntity> page = repositorio.findAllCustom(pageable);
        return page.map(c -> modelMapper.map(c, RolDTO.class));
    }
}
