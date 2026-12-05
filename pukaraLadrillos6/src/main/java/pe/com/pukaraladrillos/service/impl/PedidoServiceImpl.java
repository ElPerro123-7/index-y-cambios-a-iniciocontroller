package pe.com.pukaraladrillos.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import pe.com.pukaraladrillos.dto.DetallePedidoDTO;
import pe.com.pukaraladrillos.dto.PedidoDTO;
import pe.com.pukaraladrillos.entity.ClienteEntity;
import pe.com.pukaraladrillos.entity.DetallePedidoEntity;
import pe.com.pukaraladrillos.entity.DistritoEntity;
import pe.com.pukaraladrillos.entity.EmpleadoEntity;
import pe.com.pukaraladrillos.entity.PedidoEntity;
import pe.com.pukaraladrillos.entity.ProductoLadrilloEntity;
import pe.com.pukaraladrillos.repository.PedidoRepository;
import pe.com.pukaraladrillos.service.PedidoService;

@Service
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository repositorio;
    private final ModelMapper modelMapper;

    public PedidoServiceImpl(PedidoRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    private PedidoDTO mapToDTO(PedidoEntity entidad) {
        PedidoDTO pedido = modelMapper.map(entidad, PedidoDTO.class);

        if (entidad.getCliente() != null) {
            pedido.setClienteNombreCompleto(
                    entidad.getCliente().getNombre() + " " + entidad.getCliente().getApellidopaterno());
        }
        if (entidad.getEmpleado() != null) {
            pedido.setEmpleadoNombreCompleto(
                    entidad.getEmpleado().getNombre() + " " + entidad.getEmpleado().getApellidopaterno());
        }

        if (pedido.getDetalles() != null && !pedido.getDetalles().isEmpty()) {
            double subtotal = pedido.getDetalles().stream()
                    .mapToDouble(d -> d.getCantidad() * d.getPrecio())
                    .sum();
            double igv = subtotal * 0.18;
            pedido.setSubtotal(subtotal);
            pedido.setIgv(igv);
            pedido.setTotal(subtotal + igv);
        }

        return pedido;
    }

    @Override
    public List<PedidoDTO> findAll() {
        return repositorio.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<PedidoDTO> findAllCustom() {
        return repositorio.findAllCustom().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PedidoDTO findById(Long id) {
        PedidoEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con código: " + id));
        return mapToDTO(entidad);
    }

    @Override
    public PedidoDTO add(PedidoDTO obj) {
        PedidoEntity pedido = new PedidoEntity();

        pedido.setFecha(obj.getFecha() != null ? obj.getFecha() : LocalDateTime.now());
        pedido.setFechaEntrega(obj.getFechaEntrega());
        pedido.setDireccionEntrega(obj.getDireccionEntrega());
        pedido.setObservacion(obj.getObservacion());
        pedido.setEstado(obj.getEstado() != null ? obj.getEstado() : true);

        DistritoEntity distrito = new DistritoEntity();
        distrito.setCodigo(obj.getDistrito().getCodigo());
        pedido.setDistrito(distrito);

        ClienteEntity cliente = new ClienteEntity();
        cliente.setCodigo(obj.getCliente().getCodigo());
        pedido.setCliente(cliente);

        EmpleadoEntity empleado = new EmpleadoEntity();
        empleado.setCodigo(obj.getEmpleado().getCodigo());
        pedido.setEmpleado(empleado);

        List<DetallePedidoEntity> detalles = new ArrayList<>();
        if (obj.getDetalles() != null) {
            for (DetallePedidoDTO detDTO : obj.getDetalles()) {
                if (detDTO.getProducto() != null
                        && detDTO.getProducto().getCodigo() != null
                        && detDTO.getCantidad() > 0
                        && detDTO.getPrecio() > 0) {

                    DetallePedidoEntity detalle = new DetallePedidoEntity();
                    ProductoLadrilloEntity producto = new ProductoLadrilloEntity();
                    producto.setCodigo(detDTO.getProducto().getCodigo());

                    detalle.setProducto(producto);
                    detalle.setCantidad(detDTO.getCantidad());
                    detalle.setPrecio(detDTO.getPrecio());
                    detalle.setPedido(pedido);

                    detalles.add(detalle);
                }
            }
        }
        pedido.setDetalles(detalles);

        return mapToDTO(repositorio.save(pedido));
    }

    @Override
    public PedidoDTO update(PedidoDTO obj, Long id) {
        PedidoEntity pedido = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con código: " + id));

        pedido.setFechaEntrega(obj.getFechaEntrega());
        pedido.setDireccionEntrega(obj.getDireccionEntrega());
        pedido.setObservacion(obj.getObservacion());
        if (obj.getEstado() != null) {
            pedido.setEstado(obj.getEstado());
        }

        if (obj.getDistrito() != null && obj.getDistrito().getCodigo() != null) {
            DistritoEntity distrito = new DistritoEntity();
            distrito.setCodigo(obj.getDistrito().getCodigo());
            pedido.setDistrito(distrito);
        }

        if (obj.getCliente() != null && obj.getCliente().getCodigo() != null) {
            ClienteEntity cliente = new ClienteEntity();
            cliente.setCodigo(obj.getCliente().getCodigo());
            pedido.setCliente(cliente);
        }

        if (obj.getEmpleado() != null && obj.getEmpleado().getCodigo() != null) {
            EmpleadoEntity empleado = new EmpleadoEntity();
            empleado.setCodigo(obj.getEmpleado().getCodigo());
            pedido.setEmpleado(empleado);
        }

        if (obj.getDetalles() != null) {
            pedido.getDetalles().clear();
            for (DetallePedidoDTO detDTO : obj.getDetalles()) {
                if (detDTO.getProducto() != null
                        && detDTO.getProducto().getCodigo() != null
                        && detDTO.getCantidad() > 0
                        && detDTO.getPrecio() > 0) {

                    DetallePedidoEntity detalle = new DetallePedidoEntity();
                    ProductoLadrilloEntity producto = new ProductoLadrilloEntity();
                    producto.setCodigo(detDTO.getProducto().getCodigo());

                    detalle.setProducto(producto);
                    detalle.setCantidad(detDTO.getCantidad());
                    detalle.setPrecio(detDTO.getPrecio());
                    detalle.setPedido(pedido);

                    pedido.getDetalles().add(detalle);
                }
            }
        }

        return mapToDTO(repositorio.save(pedido));
    }

    @Override
    public PedidoDTO delete(Long id) {
        PedidoEntity objped = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con código: " + id));
        objped.setEstado(false);
        return mapToDTO(repositorio.save(objped));
    }

    @Override
    public PedidoDTO enable(Long id) {
        PedidoEntity objped = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con código: " + id));
        objped.setEstado(true);
        return mapToDTO(repositorio.save(objped));
    }

    @Override
    public Page<PedidoDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        return repositorio.findAll(pageable).map(this::mapToDTO);
    }

    @Override
    public Page<PedidoDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        return repositorio.findAllCustom(pageable).map(this::mapToDTO);
    }

    @Override
    public List<Object[]> findCabeceraDetalle(Long id) {
        return repositorio.findCabeceraDetalle(id);
    }

    @Override
    public List<Object[]> findDetallePedido(Long id) {
        return repositorio.findDetallePedido(id);
    }

    @Override
    public Long setCode() {
        return repositorio.setCode();
    }
}