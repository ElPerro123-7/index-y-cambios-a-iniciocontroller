package pe.com.pukaraladrillos.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.com.pukaraladrillos.dto.DetallePedidoDTO;
import pe.com.pukaraladrillos.entity.DetallePedidoEntity;
import pe.com.pukaraladrillos.repository.DetallePedidoRepository;
import pe.com.pukaraladrillos.service.DetallePedidoService;

@Service
public class DetallePedidoServiceImpl implements DetallePedidoService {

    private final DetallePedidoRepository repositorio;
    private final ModelMapper modelMapper;

    public DetallePedidoServiceImpl(DetallePedidoRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetallePedidoDTO> findByPedidoCodigo(Long nroped) {
        List<DetallePedidoEntity> lista = repositorio.findByPedidoCodigo(nroped);
        return lista.stream().map(d -> {
            DetallePedidoDTO dto = modelMapper.map(d, DetallePedidoDTO.class);
            //el total de la linea no existe en la BD, se calcula
            dto.setTotal(dto.getCantidad() * dto.getPrecio());
            return dto;
        }).collect(Collectors.toList());
    }
}
