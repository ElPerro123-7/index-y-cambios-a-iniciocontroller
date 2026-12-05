package pe.com.pukaraladrillos.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pe.com.pukaraladrillos.dto.SeguimientoEntregaDTO;
import pe.com.pukaraladrillos.entity.ConductorEntity;
import pe.com.pukaraladrillos.entity.EstadoEntregaEntity;
import pe.com.pukaraladrillos.entity.PedidoEntity;
import pe.com.pukaraladrillos.entity.SeguimientoEntregaEntity;
import pe.com.pukaraladrillos.entity.VehiculoEntity;
import pe.com.pukaraladrillos.repository.SeguimientoEntregaRepository;
import pe.com.pukaraladrillos.service.SeguimientoEntregaService;

@Service
public class SeguimientoEntregaServiceImpl implements SeguimientoEntregaService {

    private final SeguimientoEntregaRepository repositorio;
    private final ModelMapper modelMapper;

    public SeguimientoEntregaServiceImpl(SeguimientoEntregaRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SeguimientoEntregaDTO> findAll() {
        List<SeguimientoEntregaEntity> lista = repositorio.findAll();
        return lista.stream().map(s -> modelMapper.map(s, SeguimientoEntregaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<SeguimientoEntregaDTO> findAllCustom() {
        List<SeguimientoEntregaEntity> lista = repositorio.findAllCustom();
        return lista.stream().map(s -> modelMapper.map(s, SeguimientoEntregaDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public SeguimientoEntregaDTO findById(Long id) {
        SeguimientoEntregaEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Seguimiento no encontrado con código: " + id));
        return modelMapper.map(entidad, SeguimientoEntregaDTO.class);
    }

    @Override
    @Transactional
    public SeguimientoEntregaDTO add(SeguimientoEntregaDTO obj) {
        //validamos las claves foraneas obligatorias (todas NOT NULL en la BD)
        validarForaneas(obj);

        SeguimientoEntregaEntity objseg = modelMapper.map(obj, SeguimientoEntregaEntity.class);
        //asignamos null a codigo
        objseg.setCodigo(null);
        if (objseg.getFechaEvento() == null) {
            objseg.setFechaEvento(LocalDateTime.now());
        }
        if (objseg.getEstado() == null) {
            objseg.setEstado(true);
        }

        //cada clave foranea se mapea manual
        mapearForaneas(obj, objseg);
        return modelMapper.map(repositorio.save(objseg), SeguimientoEntregaDTO.class);
    }

    @Override
    @Transactional
    public SeguimientoEntregaDTO update(SeguimientoEntregaDTO obj, Long id) {
        SeguimientoEntregaEntity objseg = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Seguimiento no encontrado con código: " + id));
        Boolean estadoActual = objseg.getEstado();
        LocalDateTime fechaActual = objseg.getFechaEvento();
        modelMapper.map(obj, objseg);
        objseg.setCodigo(id);
        //si el formulario no envia estado o fecha, se conservan los actuales
        if (objseg.getEstado() == null) {
            objseg.setEstado(estadoActual);
        }
        if (objseg.getFechaEvento() == null) {
            objseg.setFechaEvento(fechaActual);
        }

        //solo se reemplazan las claves foraneas que vengan con codigo
        mapearForaneas(obj, objseg);
        return modelMapper.map(repositorio.save(objseg), SeguimientoEntregaDTO.class);
    }

    @Override
    @Transactional
    public SeguimientoEntregaDTO delete(Long id) {
        SeguimientoEntregaEntity objseg = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Seguimiento no encontrado con código: " + id));
        objseg.setEstado(false);
        return modelMapper.map(repositorio.save(objseg), SeguimientoEntregaDTO.class);
    }

    @Override
    @Transactional
    public SeguimientoEntregaDTO enable(Long id) {
        SeguimientoEntregaEntity objseg = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Seguimiento no encontrado con código: " + id));
        objseg.setEstado(true);
        return modelMapper.map(repositorio.save(objseg), SeguimientoEntregaDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SeguimientoEntregaDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<SeguimientoEntregaEntity> page = repositorio.findAll(pageable);
        return page.map(s -> modelMapper.map(s, SeguimientoEntregaDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SeguimientoEntregaDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<SeguimientoEntregaEntity> page = repositorio.findAllCustom(pageable);
        return page.map(s -> modelMapper.map(s, SeguimientoEntregaDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SeguimientoEntregaDTO> findByPedidoCodigo(Long nroped) {
        List<SeguimientoEntregaEntity> lista = repositorio.findByPedidoCodigo(nroped);
        return lista.stream().map(s -> modelMapper.map(s, SeguimientoEntregaDTO.class))
                .collect(Collectors.toList());
    }

    //verifica que lleguen pedido, estado de entrega, conductor y vehiculo
    private void validarForaneas(SeguimientoEntregaDTO obj) {
        if (obj.getPedido() == null || obj.getPedido().getCodigo() == null) {
            throw new RuntimeException("El seguimiento debe estar asociado a un pedido");
        }
        if (obj.getEstadoEntrega() == null || obj.getEstadoEntrega().getCodigo() == null) {
            throw new RuntimeException("Debe seleccionar un estado de entrega");
        }
        if (obj.getConductor() == null || obj.getConductor().getCodigo() == null) {
            throw new RuntimeException("Debe seleccionar un conductor");
        }
        if (obj.getVehiculo() == null || obj.getVehiculo().getCodigo() == null) {
            throw new RuntimeException("Debe seleccionar un vehículo");
        }
    }

    //asigna cada entidad foranea solo con su codigo
    private void mapearForaneas(SeguimientoEntregaDTO obj, SeguimientoEntregaEntity objseg) {
        //PedidoEntity
        if (obj.getPedido() != null && obj.getPedido().getCodigo() != null) {
            PedidoEntity pedido = new PedidoEntity();
            pedido.setCodigo(obj.getPedido().getCodigo());
            objseg.setPedido(pedido);
        }
        //EstadoEntregaEntity
        if (obj.getEstadoEntrega() != null && obj.getEstadoEntrega().getCodigo() != null) {
            EstadoEntregaEntity estadoEntrega = new EstadoEntregaEntity();
            estadoEntrega.setCodigo(obj.getEstadoEntrega().getCodigo());
            objseg.setEstadoEntrega(estadoEntrega);
        }
        //ConductorEntity
        if (obj.getConductor() != null && obj.getConductor().getCodigo() != null) {
            ConductorEntity conductor = new ConductorEntity();
            conductor.setCodigo(obj.getConductor().getCodigo());
            objseg.setConductor(conductor);
        }
        //VehiculoEntity
        if (obj.getVehiculo() != null && obj.getVehiculo().getCodigo() != null) {
            VehiculoEntity vehiculo = new VehiculoEntity();
            vehiculo.setCodigo(obj.getVehiculo().getCodigo());
            objseg.setVehiculo(vehiculo);
        }
    }
}
