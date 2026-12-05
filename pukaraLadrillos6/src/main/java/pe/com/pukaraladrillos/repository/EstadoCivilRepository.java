package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.EstadoCivilEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface EstadoCivilRepository extends GenericoRepository<EstadoCivilEntity, Long> {

    @Query("select e from EstadoCivilEntity e where e.estado = true")
    List<EstadoCivilEntity> findAllCustom();

    @Query("select e from EstadoCivilEntity e where e.estado = true")
    Page<EstadoCivilEntity> findAllCustom(Pageable pageable);
}
