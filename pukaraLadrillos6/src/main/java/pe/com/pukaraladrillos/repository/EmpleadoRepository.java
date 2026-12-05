package pe.com.pukaraladrillos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.EmpleadoEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface EmpleadoRepository extends GenericoRepository<EmpleadoEntity, Long> {

    @Query("select e from EmpleadoEntity e where e.estado = true")
    List<EmpleadoEntity> findAllCustom();

    @Query("select e from EmpleadoEntity e where e.estado = true")
    Page<EmpleadoEntity> findAllCustom(Pageable pageable);

	@Query("select c from EmpleadoEntity c where  c.usuario = ?1")
    Optional<EmpleadoEntity> findByUsuario(String usuario);
}
