package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.UnidadMedidaEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface UnidadMedidaRepository extends GenericoRepository<UnidadMedidaEntity, Long> {

    @Query("select u from UnidadMedidaEntity u where u.estado = true")
    List<UnidadMedidaEntity> findAllCustom();

    @Query("select u from UnidadMedidaEntity u where u.estado = true")
    Page<UnidadMedidaEntity> findAllCustom(Pageable pageable);
}
