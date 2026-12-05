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

import pe.com.pukaraladrillos.dto.TipoDocumentoDTO;
import pe.com.pukaraladrillos.entity.TipoDocumentoEntity;
import pe.com.pukaraladrillos.repository.TipoDocumentoRepository;
import pe.com.pukaraladrillos.service.TipoDocumentoService;

@Service
public class TipoDocumentoServiceImpl implements TipoDocumentoService {

    private final TipoDocumentoRepository repositorio;
    private final ModelMapper modelMapper;

    public TipoDocumentoServiceImpl(TipoDocumentoRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TipoDocumentoDTO> findAll() {
        List<TipoDocumentoEntity> lista = repositorio.findAll();
        return lista.stream().map(c -> modelMapper.map(c, TipoDocumentoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TipoDocumentoDTO> findAllCustom() {
        List<TipoDocumentoEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(c -> modelMapper.map(c, TipoDocumentoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TipoDocumentoDTO findById(Long id) {
        TipoDocumentoEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("TipoDocumento no encontrado con código: " + id));
        return modelMapper.map(entidad, TipoDocumentoDTO.class);
    }

    @Override
    @Transactional
    public TipoDocumentoDTO add(TipoDocumentoDTO obj) {
        TipoDocumentoEntity objtipd = modelMapper.map(obj, TipoDocumentoEntity.class);
        objtipd.setCodigo(null);
        return modelMapper.map(repositorio.save(objtipd), TipoDocumentoDTO.class);
    }

    @Override
    @Transactional
    public TipoDocumentoDTO update(TipoDocumentoDTO obj, Long id) {
        TipoDocumentoEntity objtipd = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("TipoDocumento no encontrado con código: " + id));
        modelMapper.map(obj, objtipd);
        objtipd.setCodigo(id);
        return modelMapper.map(repositorio.save(objtipd), TipoDocumentoDTO.class);
    }

    @Override
    @Transactional
    public TipoDocumentoDTO delete(Long id) {
        TipoDocumentoEntity objtipd = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("TipoDocumento no encontrado con código: " + id));
        objtipd.setEstado(false);
        return modelMapper.map(repositorio.save(objtipd), TipoDocumentoDTO.class);
    }

    @Override
    @Transactional
    public TipoDocumentoDTO enable(Long id) {
        TipoDocumentoEntity objtipd = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("TipoDocumento no encontrado con código: " + id));
        objtipd.setEstado(true);
        return modelMapper.map(repositorio.save(objtipd), TipoDocumentoDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TipoDocumentoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<TipoDocumentoEntity> page = repositorio.findAll(pageable);
        return page.map(c -> modelMapper.map(c, TipoDocumentoDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TipoDocumentoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<TipoDocumentoEntity> page = repositorio.findAllCustom(pageable);
        return page.map(c -> modelMapper.map(c, TipoDocumentoDTO.class));
    }
}
