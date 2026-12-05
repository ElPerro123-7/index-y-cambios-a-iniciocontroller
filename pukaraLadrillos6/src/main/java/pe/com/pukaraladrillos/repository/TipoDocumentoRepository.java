package pe.com.pukaraladrillos.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import pe.com.pukaraladrillos.entity.TipoDocumentoEntity;
import pe.com.pukaraladrillos.repository.generic.GenericoRepository;

public interface TipoDocumentoRepository extends GenericoRepository<TipoDocumentoEntity, Long> {

    @Query("select t from TipoDocumentoEntity t where t.estado = true")
    List<TipoDocumentoEntity> findAllCustom();

    @Query("select t from TipoDocumentoEntity t where t.estado = true")
    Page<TipoDocumentoEntity> findAllCustom(Pageable pageable);
}
