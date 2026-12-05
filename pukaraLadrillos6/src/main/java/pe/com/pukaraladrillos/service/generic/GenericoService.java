package pe.com.pukaraladrillos.service.generic;

import java.util.List;

import org.springframework.data.domain.Page;

public interface GenericoService<T> {
    List<T> findAll();
    List<T> findAllCustom();
    T findById(Long id);
    T add(T obj);
    T update(T obj, Long id);
    T delete(Long id);
    T enable(Long id);
    Page<T> findPage(int pagina, int cantidad);
    Page<T> findCustomPage(int pagina, int cantidad);
}
