package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.TipoLadrilloEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface TipoLadrilloRepository extends GenericoRepository<TipoLadrilloEntity, Long> {

    @Query("select t from TipoLadrilloEntity t where t.estado = true")
    List<TipoLadrilloEntity> findAllCustom();

    @Query("select t from TipoLadrilloEntity t where t.estado = true")
    Page<TipoLadrilloEntity> findAllCustom(Pageable pageable);
}
