package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.SexoEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface SexoRepository extends GenericoRepository<SexoEntity, Long> {

    @Query("select s from SexoEntity s where s.estado = true")
    List<SexoEntity> findAllCustom();

    @Query("select s from SexoEntity s where s.estado = true")
    Page<SexoEntity> findAllCustom(Pageable pageable);
}
