package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.RolEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface RolRepository extends GenericoRepository<RolEntity, Long> {

    @Query("select r from RolEntity r where r.estado = true")
    List<RolEntity> findAllCustom();

    @Query("select r from RolEntity r where r.estado = true")
    Page<RolEntity> findAllCustom(Pageable pageable);
}
