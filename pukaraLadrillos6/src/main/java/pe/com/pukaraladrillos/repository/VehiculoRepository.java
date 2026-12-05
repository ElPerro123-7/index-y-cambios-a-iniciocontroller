package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.VehiculoEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface VehiculoRepository extends GenericoRepository<VehiculoEntity, Long> {
	
    @Query("select c from VehiculoEntity c where c.estado = true")
    List<VehiculoEntity> findAllCustom();

    @Query("select c from VehiculoEntity c where c.estado = true")
    Page<VehiculoEntity> findAllCustom(Pageable pageable);

}
