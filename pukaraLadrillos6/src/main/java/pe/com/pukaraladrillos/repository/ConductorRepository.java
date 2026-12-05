package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.ConductorEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;


public interface ConductorRepository extends GenericoRepository<ConductorEntity, Long> {

    @Query("select c from ConductorEntity c where c.estado = true")
    List<ConductorEntity> findAllCustom();
	
	
    @Query("select c from ConductorEntity c where c.estado = true")
    Page<ConductorEntity> findAllCustom(Pageable pageable);
}
