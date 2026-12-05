package pe.com.pukaraladrillos.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import pe.com.pukaraladrillos.dto.ClienteDTO;
import pe.com.pukaraladrillos.dto.ConductorDTO;
import pe.com.pukaraladrillos.dto.EmpleadoDTO;
import pe.com.pukaraladrillos.dto.PedidoDTO;
import pe.com.pukaraladrillos.dto.ProductoLadrilloDTO;
import pe.com.pukaraladrillos.dto.SeguimientoEntregaDTO;
import pe.com.pukaraladrillos.entity.ClienteEntity;
import pe.com.pukaraladrillos.entity.ConductorEntity;
import pe.com.pukaraladrillos.entity.EmpleadoEntity;
import pe.com.pukaraladrillos.entity.PedidoEntity;
import pe.com.pukaraladrillos.entity.ProductoLadrilloEntity;
import pe.com.pukaraladrillos.entity.SeguimientoEntregaEntity;

@Configuration
public class ModelMapping {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.getConfiguration()
            .setMatchingStrategy(MatchingStrategies.STANDARD)
            .setAmbiguityIgnored(true);


        // Cliente -> distrito, sexo, tipodocumento y estadocivil
        modelMapper.emptyTypeMap(ClienteDTO.class, ClienteEntity.class)
            .addMappings(mapper -> {
                mapper.skip(ClienteEntity::setDistrito);
                mapper.skip(ClienteEntity::setSexo);
                mapper.skip(ClienteEntity::setTipodocumento);
               // mapper.skip(ClienteEntity::setEstadocivil);
            }).implicitMappings();

        // Empleado -> distrito, sexo, rol y tipodocumento
        modelMapper.emptyTypeMap(EmpleadoDTO.class, EmpleadoEntity.class)
            .addMappings(mapper -> {
                mapper.skip(EmpleadoEntity::setDistrito);
                mapper.skip(EmpleadoEntity::setSexo);
                mapper.skip(EmpleadoEntity::setRol);
                mapper.skip(EmpleadoEntity::setTipodocumento);
                mapper.skip(EmpleadoEntity::setEstadocivil);
            }).implicitMappings();
        
     // Conductor -> tipodocumento
        modelMapper.emptyTypeMap(ConductorDTO.class, ConductorEntity.class)
            .addMappings(mapper -> {
                mapper.skip(ConductorEntity::setTipodocumento);
            }).implicitMappings();

     // SeguimientoEntrega -> pedido, estadoentrega, conductor y vehiculo
        modelMapper.emptyTypeMap(SeguimientoEntregaDTO.class, SeguimientoEntregaEntity.class)
            .addMappings(mapper -> {
                mapper.skip(SeguimientoEntregaEntity::setPedido);
                mapper.skip(SeguimientoEntregaEntity::setEstadoEntrega);
                mapper.skip(SeguimientoEntregaEntity::setConductor);
                mapper.skip(SeguimientoEntregaEntity::setVehiculo);
            }).implicitMappings();
        
     // ProductoLadrillo -> tipoladrillo y unidadmedida
        modelMapper.emptyTypeMap(ProductoLadrilloDTO.class, ProductoLadrilloEntity.class)
            .addMappings(mapper -> {
                mapper.skip(ProductoLadrilloEntity::setTipoladrillo);
                mapper.skip(ProductoLadrilloEntity::setUnidadmedida);
            }).implicitMappings();
        
        // Pedido
        modelMapper.emptyTypeMap(PedidoDTO.class, PedidoEntity.class)
        .addMappings(mapper -> {
            mapper.skip(PedidoEntity::setDistrito);
            mapper.skip(PedidoEntity::setCliente);
            mapper.skip(PedidoEntity::setEmpleado);
            mapper.skip(PedidoEntity::setDetalles);
        }).implicitMappings();
        return modelMapper;
    }
}
