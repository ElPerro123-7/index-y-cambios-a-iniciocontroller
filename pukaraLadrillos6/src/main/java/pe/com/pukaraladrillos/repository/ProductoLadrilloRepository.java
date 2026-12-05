package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.ProductoLadrilloEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface ProductoLadrilloRepository extends GenericoRepository<ProductoLadrilloEntity, Long> {

    @Query("select p from ProductoLadrilloEntity p where p.estado = true")
    List<ProductoLadrilloEntity> findAllCustom();

    @Query("select p from ProductoLadrilloEntity p where p.estado = true")
    Page<ProductoLadrilloEntity> findAllCustom(Pageable pageable);
}
