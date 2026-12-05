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

import pe.com.pukaraladrillos.dto.SexoDTO;
import pe.com.pukaraladrillos.entity.SexoEntity;
import pe.com.pukaraladrillos.repository.SexoRepository;
import pe.com.pukaraladrillos.service.SexoService;

@Service
public class SexoServiceImpl implements SexoService {

    private final SexoRepository repositorio;
    private final ModelMapper modelMapper;

    public SexoServiceImpl(SexoRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SexoDTO> findAll() {
        List<SexoEntity> lista = repositorio.findAll();
        return lista.stream().map(c -> modelMapper.map(c, SexoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<SexoDTO> findAllCustom() {
        List<SexoEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(c -> modelMapper.map(c, SexoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public SexoDTO findById(Long id) {
        SexoEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Sexo no encontrado con código: " + id));
        return modelMapper.map(entidad, SexoDTO.class);
    }

    @Override
    @Transactional
    public SexoDTO add(SexoDTO obj) {
        SexoEntity objsex = modelMapper.map(obj, SexoEntity.class);
        objsex.setCodigo(null);
        return modelMapper.map(repositorio.save(objsex), SexoDTO.class);
    }

    @Override
    @Transactional
    public SexoDTO update(SexoDTO obj, Long id) {
        SexoEntity objsex = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Sexo no encontrado con código: " + id));
        modelMapper.map(obj, objsex);
        objsex.setCodigo(id);
        return modelMapper.map(repositorio.save(objsex), SexoDTO.class);
    }

    @Override
    @Transactional
    public SexoDTO delete(Long id) {
        SexoEntity objsex = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Sexo no encontrado con código: " + id));
        objsex.setEstado(false);
        return modelMapper.map(repositorio.save(objsex), SexoDTO.class);
    }

    @Override
    @Transactional
    public SexoDTO enable(Long id) {
        SexoEntity objsex = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Sexo no encontrado con código: " + id));
        objsex.setEstado(true);
        return modelMapper.map(repositorio.save(objsex), SexoDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SexoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<SexoEntity> page = repositorio.findAll(pageable);
        return page.map(c -> modelMapper.map(c, SexoDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SexoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<SexoEntity> page = repositorio.findAllCustom(pageable);
        return page.map(c -> modelMapper.map(c, SexoDTO.class));
    }
}
