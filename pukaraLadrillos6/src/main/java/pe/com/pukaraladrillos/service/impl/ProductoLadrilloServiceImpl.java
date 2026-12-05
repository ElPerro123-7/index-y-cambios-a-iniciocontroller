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

import pe.com.pukaraladrillos.dto.ProductoLadrilloDTO;
import pe.com.pukaraladrillos.entity.ProductoLadrilloEntity;
import pe.com.pukaraladrillos.entity.TipoLadrilloEntity;
import pe.com.pukaraladrillos.entity.UnidadMedidaEntity;
import pe.com.pukaraladrillos.repository.ProductoLadrilloRepository;
import pe.com.pukaraladrillos.service.ProductoLadrilloService;

@Service
public class ProductoLadrilloServiceImpl implements ProductoLadrilloService {

    private final ProductoLadrilloRepository repositorio;
    private final ModelMapper modelMapper;

    public ProductoLadrilloServiceImpl(ProductoLadrilloRepository repositorio, ModelMapper modelMapper) {
        this.repositorio = repositorio;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoLadrilloDTO> findAll() {
        List<ProductoLadrilloEntity> lista = repositorio.findAll();
        return lista.stream()
                .map(p -> modelMapper.map(p, ProductoLadrilloDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoLadrilloDTO> findAllCustom() {
        List<ProductoLadrilloEntity> lista = repositorio.findAllCustom();
        return lista.stream()
                .map(p -> modelMapper.map(p, ProductoLadrilloDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoLadrilloDTO findById(Long id) {
        ProductoLadrilloEntity entidad = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("ProductoLadrillo no encontrado con código: " + id));
        return modelMapper.map(entidad, ProductoLadrilloDTO.class);
    }

    @Override
    @Transactional
    public ProductoLadrilloDTO add(ProductoLadrilloDTO obj) {
        //validamos las claves foraneas obligatorias (codtipolad y codunimed son NOT NULL)
        if (obj.getTipoladrillo() == null || obj.getTipoladrillo().getCodigo() == null) {
            throw new RuntimeException("Debe seleccionar un tipo de ladrillo para el producto");
        }
        if (obj.getUnidadmedida() == null || obj.getUnidadmedida().getCodigo() == null) {
            throw new RuntimeException("Debe seleccionar una unidad de medida para el producto");
        }

        ProductoLadrilloEntity objprod = modelMapper.map(obj, ProductoLadrilloEntity.class);
        //asignamos null a codigo
        objprod.setCodigo(null);
        if (objprod.getEstado() == null) {
            objprod.setEstado(true);
        }

        //cada clave foranea se mapea manual
        mapearForaneas(obj, objprod);
        return modelMapper.map(repositorio.save(objprod), ProductoLadrilloDTO.class);
    }

    //asigna TipoLadrilloEntity y UnidadMedidaEntity solo con su codigo
    private void mapearForaneas(ProductoLadrilloDTO obj, ProductoLadrilloEntity objprod) {
        //TipoLadrilloEntity
        if (obj.getTipoladrillo() != null && obj.getTipoladrillo().getCodigo() != null) {
            TipoLadrilloEntity tipoladrillo = new TipoLadrilloEntity();
            tipoladrillo.setCodigo(obj.getTipoladrillo().getCodigo());
            objprod.setTipoladrillo(tipoladrillo);
        }
        //UnidadMedidaEntity
        if (obj.getUnidadmedida() != null && obj.getUnidadmedida().getCodigo() != null) {
            UnidadMedidaEntity unidadmedida = new UnidadMedidaEntity();
            unidadmedida.setCodigo(obj.getUnidadmedida().getCodigo());
            objprod.setUnidadmedida(unidadmedida);
        }
    }

    @Override
    @Transactional
    public ProductoLadrilloDTO update(ProductoLadrilloDTO obj, Long id) {
        ProductoLadrilloEntity objprod = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("ProductoLadrillo no encontrado con código: " + id));
        Boolean estadoActual = objprod.getEstado();
        modelMapper.map(obj, objprod);
        objprod.setCodigo(id);
        if (objprod.getEstado() == null) {
            objprod.setEstado(estadoActual);
        }

        //cada clave foranea se mapea manual
        mapearForaneas(obj, objprod);
        return modelMapper.map(repositorio.save(objprod), ProductoLadrilloDTO.class);
    }

    @Override
    @Transactional
    public ProductoLadrilloDTO delete(Long id) {
        ProductoLadrilloEntity objprod = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("ProductoLadrillo no encontrado con código: " + id));
        objprod.setEstado(false);
        return modelMapper.map(repositorio.save(objprod), ProductoLadrilloDTO.class);
    }

    @Override
    @Transactional
    public ProductoLadrilloDTO enable(Long id) {
        ProductoLadrilloEntity objprod = repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("ProductoLadrillo no encontrado con código: " + id));
        objprod.setEstado(true);
        return modelMapper.map(repositorio.save(objprod), ProductoLadrilloDTO.class);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoLadrilloDTO> findPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<ProductoLadrilloEntity> page = repositorio.findAll(pageable);
        return page.map(p -> modelMapper.map(p, ProductoLadrilloDTO.class));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductoLadrilloDTO> findCustomPage(int pagina, int cantidad) {
        Pageable pageable = PageRequest.of(pagina, cantidad, Sort.by("codigo").ascending());
        Page<ProductoLadrilloEntity> page = repositorio.findAllCustom(pageable);
        return page.map(p -> modelMapper.map(p, ProductoLadrilloDTO.class));
    }
}