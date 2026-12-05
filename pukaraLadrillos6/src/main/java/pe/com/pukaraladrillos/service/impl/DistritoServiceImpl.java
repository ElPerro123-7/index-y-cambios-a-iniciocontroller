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

import pe.com.pukaraladrillos.dto.DistritoDTO;
import pe.com.pukaraladrillos.entity.DistritoEntity;
import pe.com.pukaraladrillos.repository.DistritoRepository;
import pe.com.pukaraladrillos.service.DistritoService;

@Service
public class DistritoServiceImpl implements DistritoService {

    private final DistritoRepository repositorio;
    private final ModelMapper modelMapper;

    public DistritoServiceImpl(DistritoRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DistritoDTO> findAll() {
        List<DistritoEntity> lista = repositorio.findAll();
        return lista.stream().map(c -> modelMapper.map(c, DistritoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DistritoDTO> findAllCustom() {
        List<DistritoEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(c -> modelMapper.map(c, DistritoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public DistritoDTO findById(Long id) {
        DistritoEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Distrito no encontrado con código: " + id));
        return modelMapper.map(entidad, DistritoDTO.class);
    }

    @Override
    @Transactional
    public DistritoDTO add(DistritoDTO obj) {
        DistritoEntity objdis = modelMapper.map(obj, DistritoEntity.class);
        objdis.setCodigo(null);
        return modelMapper.map(repositorio.save(objdis), DistritoDTO.class);
    }

    @Override
    @Transactional
    public DistritoDTO update(DistritoDTO obj, Long id) {
        DistritoEntity objdis = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Distrito no encontrado con código: " + id));
        modelMapper.map(obj, objdis);
        objdis.setCodigo(id);
        return modelMapper.map(repositorio.save(objdis), DistritoDTO.class);
    }

    @Override
    @Transactional
    public DistritoDTO delete(Long id) {
        DistritoEntity objdis = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Distrito no encontrado con código: " + id));
        objdis.setEstado(false);
        return modelMapper.map(repositorio.save(objdis), DistritoDTO.class);
    }

    @Override
    @Transactional
    public DistritoDTO enable(Long id) {
        DistritoEntity objdis = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Distrito no encontrado con código: " + id));
        objdis.setEstado(true);
        return modelMapper.map(repositorio.save(objdis), DistritoDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DistritoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<DistritoEntity> page = repositorio.findAll(pageable);
        return page.map(c -> modelMapper.map(c, DistritoDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DistritoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<DistritoEntity> page = repositorio.findAllCustom(pageable);
        return page.map(c -> modelMapper.map(c, DistritoDTO.class));
    }
}
