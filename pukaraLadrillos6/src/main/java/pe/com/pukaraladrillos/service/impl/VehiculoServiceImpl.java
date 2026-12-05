package pe.com.pukaraladrillos.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.pukaraladrillos.dto.VehiculoDTO;
import pe.com.pukaraladrillos.entity.VehiculoEntity;
import pe.com.pukaraladrillos.repository.VehiculoRepository;
import pe.com.pukaraladrillos.service.VehiculoService;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository repositorio;
    private final ModelMapper modelMapper;

    public VehiculoServiceImpl(VehiculoRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<VehiculoDTO> findAll() {
        List<VehiculoEntity> lista = repositorio.findAll();
        return lista.stream()
                .map(v -> modelMapper.map(v, VehiculoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<VehiculoDTO> findAllCustom() {
        List<VehiculoEntity> lista = repositorio.findAllCustom();
        return lista.stream()
                .map(v -> modelMapper.map(v, VehiculoDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public VehiculoDTO findById(Long id) {
        VehiculoEntity objVeh = repositorio.findById(id).get();
        return modelMapper.map(objVeh, VehiculoDTO.class);
    }

    @Override
    public VehiculoDTO add(VehiculoDTO obj) {
        VehiculoEntity objVeh = modelMapper.map(obj, VehiculoEntity.class);
        objVeh.setCodigo(null);
        return modelMapper.map(repositorio.save(objVeh), VehiculoDTO.class);
    }

    @Override
    public VehiculoDTO update(VehiculoDTO obj, Long id) {
        VehiculoEntity objVeh = repositorio.findById(id).get();
        modelMapper.map(obj, objVeh);
        return modelMapper.map(repositorio.save(objVeh), VehiculoDTO.class);
    }

    @Override
    public VehiculoDTO delete(Long id) {
        VehiculoEntity objVeh = repositorio.findById(id).get();
        objVeh.setEstado(false);
        return modelMapper.map(repositorio.save(objVeh), VehiculoDTO.class);
    }

    @Override
    public VehiculoDTO enable(Long id) {
        VehiculoEntity objVeh = repositorio.findById(id).get();
        objVeh.setEstado(true);
        return modelMapper.map(repositorio.save(objVeh), VehiculoDTO.class);
    }

    @Override
    public Page<VehiculoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<VehiculoEntity> page = repositorio.findAll(pageable);
        return page.map(m -> modelMapper.map(m, VehiculoDTO.class));
    }

    @Override
    public Page<VehiculoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<VehiculoEntity> page = repositorio.findAllCustom(pageable);
        return page.map(m -> modelMapper.map(m, VehiculoDTO.class));
    }
}