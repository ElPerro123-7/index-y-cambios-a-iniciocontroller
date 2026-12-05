package pe.com.pukaraladrillos.security;

import java.util.Collection;

import org.springframework.lang.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

public class EmpleadoUserDetails extends User {

    private static final long serialVersionUID = 1L;

    private final Long codigo;
    private final String nombrecompleto;
    private final String usuario;
    private final String rol;

    public EmpleadoUserDetails(String username, @Nullable String password,
                               Collection<? extends GrantedAuthority> authorities,
                               Long codigo, String nombrecompleto, String rol) {
        super(username, password, authorities);
        this.codigo = codigo;
        this.nombrecompleto = nombrecompleto;
        this.usuario = username;
        this.rol = rol;
    }

    public Long getCodigo() {
        return codigo;
    }

    public String getNombrecompleto() {
        return nombrecompleto;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getRol() {
        return rol;
    }
}
