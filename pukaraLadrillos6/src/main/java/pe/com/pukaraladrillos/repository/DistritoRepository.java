package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.DistritoEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface DistritoRepository extends GenericoRepository<DistritoEntity, Long> {

    @Query("select d from DistritoEntity d where d.estado = true")
    List<DistritoEntity> findAllCustom();

    @Query("select d from DistritoEntity d where d.estado = true")
    Page<DistritoEntity> findAllCustom(Pageable pageable);
}
