package pe.com.pukaraladrillos.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.pukaraladrillos.dto.UnidadMedidaDTO;
import pe.com.pukaraladrillos.entity.UnidadMedidaEntity;
import pe.com.pukaraladrillos.repository.UnidadMedidaRepository;
import pe.com.pukaraladrillos.service.UnidadMedidaService;

@Service
public class UnidadMedidaServiceImpl implements UnidadMedidaService {

    private final UnidadMedidaRepository repositorio;
    private final ModelMapper modelMapper;

    public UnidadMedidaServiceImpl(UnidadMedidaRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<UnidadMedidaDTO> findAll() {
        List<UnidadMedidaEntity> lista = repositorio.findAll();
        return lista.stream().map(u -> modelMapper.map(u, UnidadMedidaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<UnidadMedidaDTO> findAllCustom() {
        List<UnidadMedidaEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(u -> modelMapper.map(u, UnidadMedidaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public UnidadMedidaDTO findById(Long id) {
        UnidadMedidaEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Unidad de medida no encontrada con código: " + id));
        return modelMapper.map(entidad, UnidadMedidaDTO.class);
    }

    @Override
    public UnidadMedidaDTO add(UnidadMedidaDTO obj) {
        UnidadMedidaEntity objuni = modelMapper.map(obj, UnidadMedidaEntity.class);
        objuni.setCodigo(null);
        if (objuni.getEstado() == null) {
            objuni.setEstado(true);
        }
        return modelMapper.map(repositorio.save(objuni), UnidadMedidaDTO.class);
    }

    @Override
    public UnidadMedidaDTO update(UnidadMedidaDTO obj, Long id) {
        UnidadMedidaEntity objuni = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Unidad de medida no encontrada con código: " + id));
        Boolean estadoActual = objuni.getEstado();
        modelMapper.map(obj, objuni);
        objuni.setCodigo(id);
        if (objuni.getEstado() == null) {
            objuni.setEstado(estadoActual);
        }
        return modelMapper.map(repositorio.save(objuni), UnidadMedidaDTO.class);
    }

    @Override
    public UnidadMedidaDTO delete(Long id) {
        UnidadMedidaEntity objuni = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Unidad de medida no encontrada con código: " + id));
        objuni.setEstado(false);
        return modelMapper.map(repositorio.save(objuni), UnidadMedidaDTO.class);
    }

    @Override
    public UnidadMedidaDTO enable(Long id) {
        UnidadMedidaEntity objuni = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Unidad de medida no encontrada con código: " + id));
        objuni.setEstado(true);
        return modelMapper.map(repositorio.save(objuni), UnidadMedidaDTO.class);
    }

    @Override
    public Page<UnidadMedidaDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<UnidadMedidaEntity> page = repositorio.findAll(pageable);
        return page.map(u -> modelMapper.map(u, UnidadMedidaDTO.class));
    }

    @Override
    public Page<UnidadMedidaDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<UnidadMedidaEntity> page = repositorio.findAllCustom(pageable);
        return page.map(u -> modelMapper.map(u, UnidadMedidaDTO.class));
    }
}