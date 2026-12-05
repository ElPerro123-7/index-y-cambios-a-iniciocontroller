package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.EstadoEntregaEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface EstadoEntregaRepository extends GenericoRepository<EstadoEntregaEntity, Long> {

    @Query("select e from EstadoEntregaEntity e where e.estado = true")
    List<EstadoEntregaEntity> findAllCustom();

    @Query("select e from EstadoEntregaEntity e where e.estado = true")
    Page<EstadoEntregaEntity> findAllCustom(Pageable pageable);
}
