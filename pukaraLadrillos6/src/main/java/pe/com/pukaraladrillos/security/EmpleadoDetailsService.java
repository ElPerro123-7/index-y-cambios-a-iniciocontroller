package pe.com.pukaraladrillos.security;

import java.util.Collections;
import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


 @Service
 public class EmpleadoDetailsService implements UserDetailsService {
	 
	    private static final String SQL_LOGIN = """
	            SELECT e.codemp, e.usuemp, e.claemp, e.estado,
	                   e.nombre, e.apellidopaterno, e.apellidomaterno,
	                   r.nombre
	            FROM empleado e
	            LEFT JOIN rol r ON r.codrol = e.codrol
	            WHERE e.usuemp = :usuario
	            """;

	    @PersistenceContext
	    private EntityManager entityManager;

	    @Override
	    @Transactional(readOnly = true)
	    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	        List<?> filas = entityManager.createNativeQuery(SQL_LOGIN)
	                .setParameter("usuario", username)
	                .getResultList();

	        if (filas.isEmpty()) {
	            throw new UsernameNotFoundException("Usuario no encontrado: " + username);
	        }

	        Object[] fila = (Object[]) filas.get(0);

	        Long codigo = fila[0] instanceof Number n ? n.longValue() : null;
	        String usuario = texto(fila[1]);
	        String clave = texto(fila[2]);

	        if (!estaHabilitado(fila[3])) {
	            throw new UsernameNotFoundException("El empleado se encuentra inhabilitado: " + username);
	        }

	        String nombrecompleto = (texto(fila[4]) + " " + texto(fila[5]) + " " + texto(fila[6])).trim();

	        String nombreRol = texto(fila[7]);
	        String rol = nombreRol.isBlank() ? "USER" : nombreRol;

	        String autoridadRol = "ROLE_" + rol.toUpperCase().replaceAll("\\s+", "_");

	        return new EmpleadoUserDetails(
	                usuario,
	                clave,
	                Collections.singletonList(new SimpleGrantedAuthority(autoridadRol)),
	                codigo,
	                nombrecompleto,
	                rol
	        );
	    }

	    private static String texto(Object valor) {
	        return valor == null ? "" : valor.toString().trim();
	    }

	    private static boolean estaHabilitado(Object valor) {
	        if (valor instanceof Boolean b) {
	            return b;
	        }
	        if (valor instanceof Number n) {
	            return n.intValue() != 0;
	        }
	        if (valor instanceof byte[] bytes) {
	            for (byte b : bytes) {
	                if (b != 0) {
	                    return true;
	                }
	            }
	            return false;
	        }
	        if (valor != null) {
	            String s = valor.toString().trim();
	            return "1".equals(s) || "true".equalsIgnoreCase(s);
	        }
	        return false;
	    }
	}