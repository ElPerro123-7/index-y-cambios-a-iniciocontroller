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

import pe.com.pukaraladrillos.dto.TipoLadrilloDTO;
import pe.com.pukaraladrillos.entity.TipoLadrilloEntity;
import pe.com.pukaraladrillos.repository.TipoLadrilloRepository;
import pe.com.pukaraladrillos.service.TipoLadrilloService;

@Service
public class TipoLadrilloServiceImpl implements TipoLadrilloService {

    private final TipoLadrilloRepository repositorio;
    private final ModelMapper modelMapper;

    public TipoLadrilloServiceImpl(TipoLadrilloRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TipoLadrilloDTO> findAll() {
        List<TipoLadrilloEntity> lista = repositorio.findAll();
        return lista.stream().map(t -> modelMapper.map(t, TipoLadrilloDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<TipoLadrilloDTO> findAllCustom() {
        List<TipoLadrilloEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(t -> modelMapper.map(t, TipoLadrilloDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public TipoLadrilloDTO findById(Long id) {
        TipoLadrilloEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de ladrillo no encontrado con código: " + id));
        return modelMapper.map(entidad, TipoLadrilloDTO.class);
    }

    @Override
    @Transactional
    public TipoLadrilloDTO add(TipoLadrilloDTO obj) {
        TipoLadrilloEntity objtip = modelMapper.map(obj, TipoLadrilloEntity.class);
        //asignamos null a codigo
        objtip.setCodigo(null);
        if (objtip.getEstado() == null) {
            objtip.setEstado(true);
        }
        return modelMapper.map(repositorio.save(objtip), TipoLadrilloDTO.class);
    }

    @Override
    @Transactional
    public TipoLadrilloDTO update(TipoLadrilloDTO obj, Long id) {
        TipoLadrilloEntity objtip = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de ladrillo no encontrado con código: " + id));
        Boolean estadoActual = objtip.getEstado();
        modelMapper.map(obj, objtip);
        objtip.setCodigo(id);
        //si el formulario no envia el estado, se conserva el actual
        if (objtip.getEstado() == null) {
            objtip.setEstado(estadoActual);
        }
        return modelMapper.map(repositorio.save(objtip), TipoLadrilloDTO.class);
    }

    @Override
    @Transactional
    public TipoLadrilloDTO delete(Long id) {
        TipoLadrilloEntity objtip = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de ladrillo no encontrado con código: " + id));
        objtip.setEstado(false);
        return modelMapper.map(repositorio.save(objtip), TipoLadrilloDTO.class);
    }

    @Override
    @Transactional
    public TipoLadrilloDTO enable(Long id) {
        TipoLadrilloEntity objtip = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de ladrillo no encontrado con código: " + id));
        objtip.setEstado(true);
        return modelMapper.map(repositorio.save(objtip), TipoLadrilloDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TipoLadrilloDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<TipoLadrilloEntity> page = repositorio.findAll(pageable);
        return page.map(t -> modelMapper.map(t, TipoLadrilloDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TipoLadrilloDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<TipoLadrilloEntity> page = repositorio.findAllCustom(pageable);
        return page.map(t -> modelMapper.map(t, TipoLadrilloDTO.class));
    }
}
