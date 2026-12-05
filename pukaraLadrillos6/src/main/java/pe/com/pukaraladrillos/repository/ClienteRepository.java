package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.ClienteEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface ClienteRepository extends GenericoRepository<ClienteEntity, Long> {

    @Query("select c from ClienteEntity c where c.estado = true")
    List<ClienteEntity> findAllCustom();

    @Query("select c from ClienteEntity c where c.estado = true")
    Page<ClienteEntity> findAllCustom(Pageable pageable);
}
